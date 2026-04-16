package com.smartcampus.event;

import com.smartcampus.entity.Booking;
import com.smartcampus.entity.Booking.BookingStatus;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class BookingStatusChangedEvent extends ApplicationEvent {
    private final Booking booking;
    private final BookingStatus oldStatus;

    public BookingStatusChangedEvent(Object source, Booking booking, BookingStatus oldStatus) {
        super(source);
        this.booking = booking;
        this.oldStatus = oldStatus;
    }
}
