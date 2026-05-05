package com.adetayo.tickets.controllers;

import com.adetayo.tickets.domain.CreateEventRequest;
import com.adetayo.tickets.domain.dtos.CreateEventRequestsDto;
import com.adetayo.tickets.domain.dtos.CreateEventResponseDto;
import com.adetayo.tickets.domain.dtos.GetEventDetailsResponseDto;
import com.adetayo.tickets.domain.dtos.ListEventResponseDto;
import com.adetayo.tickets.domain.entities.Event;
import com.adetayo.tickets.mappers.EventMapper;
import com.adetayo.tickets.services.EventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/events")
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;
    private final EventMapper eventMapper;

    @PostMapping
    public ResponseEntity<CreateEventResponseDto> createEvent(
            @AuthenticationPrincipal Jwt jwt,
           @Valid @RequestBody CreateEventRequestsDto createEventRequestsDto
            ) {
       CreateEventRequest createEventRequest = eventMapper.fromDto(createEventRequestsDto);
       UUID userId = UUID.fromString(jwt.getSubject());

       Event createdEvent = eventService.createEvent(userId,createEventRequest);
       CreateEventResponseDto createEventResponseDto = eventMapper.toDto(createdEvent);
       return new ResponseEntity<>(createEventResponseDto,HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<ListEventResponseDto>> listEvents(
            @AuthenticationPrincipal Jwt jwt,
            Pageable pageable
    ){
         UUID userId = parseUserId(jwt);
         Page<Event> events = eventService.listEventForOrganizer(userId, pageable);
         return ResponseEntity.ok(
                 events.map(eventMapper::toListEventResponseDto)
         );
    }

    @GetMapping("{eventId}")
    public ResponseEntity<GetEventDetailsResponseDto> getEvent(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable UUID eventId
    ){
       UUID userId= parseUserId(jwt);
     return eventService.getEventForOrganizer(userId, eventId)
               .map(eventMapper::toGetEventDetailsResponseDto)
               .map(ResponseEntity::ok)
               .orElse(ResponseEntity.notFound().build());

    }

    private UUID parseUserId(Jwt jwt){
        return UUID.fromString(jwt.getSubject());
    }
}
