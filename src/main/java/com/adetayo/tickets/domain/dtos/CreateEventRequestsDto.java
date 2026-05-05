package com.adetayo.tickets.domain.dtos;



import com.adetayo.tickets.domain.entities.EventStatusEnum;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotEmpty;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateEventRequestsDto {

    @NotBlank(message = "Event name is required")
    private String name;
    
    private LocalDateTime startDate;
    
    private LocalDateTime endDate;
    
    @NotBlank(message = "Venue information is required")
    private String venue;
    
    private LocalDateTime salesStart;
    
    private LocalDateTime salesEnd;
    
    @NotNull(message = "Event status must be provided")
    private EventStatusEnum status;

    @NotEmpty(message ="At least one ticket type is required")
    @Valid
    private List<CreateTicketTypeRequestDto> ticketTypes;
}
// THIS TO BE USED IN THE PRESENTATION LAYER
