package com.cinema.cinema_backend.common;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.Clock;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Component
@RequiredArgsConstructor
public class IDGenerator {

    private static final DateTimeFormatter YYYYMMDD = DateTimeFormatter.BASIC_ISO_DATE;
    private static final DateTimeFormatter YYMMDD = DateTimeFormatter.ofPattern("yyMMdd");

    private final SequenceService sequenceService;
    private final Clock clock;


    public String seatId(String hallId, String seatNo) {
        return hallId + "-" + seatNo;
    }

    public String showId(String hallId, LocalDate showDate, String timeSlotId) {
        return hallId + "-" + showDate.format(YYYYMMDD) + "-" + timeSlotId;
    }


    public String cinemaId() {
        return "CN" + pad(next("CINEMA"), 4);
    }

    public String hallId(String cinemaId) {
        return cinemaId + "-H" + pad(next("HALL:" + cinemaId), 2);
    }

    public String seatTypeId() {
        return "ST" + pad(next("SEAT_TYPE"), 2);
    }

    public String timeSlotId() {
        return "T" + pad(next("TIME_SLOT"), 3);
    }


    public String genreId() {
        return "G" + pad(next("GENRE"), 3);
    }

    public String movieId() {
        String year = String.valueOf(today().getYear());
        return "MV" + year + pad(next("MOVIE:" + year), 4);
    }

    public String movieDescriptionId() {
        return "MD" + pad(next("MOVIE_DESC"), 8);
    }


    public String foodItemId() {
        return "F" + pad(next("FOOD_ITEM"), 4);
    }

    public String foodPackageId() {
        return "P" + pad(next("FOOD_PACKAGE"), 3);
    }


    public String userId() {
        return "U" + pad(next("USER"), 9);
    }

    public String roleAssignmentId() {
        return "RA" + pad(next("ROLE_ASSIGNMENT"), 8);
    }


    public String bookingId() {
        return daily("BK");
    }

    public String paymentId() {
        return daily("PY");
    }

    public String ticketNo() {
        return daily("TK");
    }


    private String daily(String prefix) {
        String date = today().format(YYMMDD);
        return prefix + date + pad(next(prefix + ":" + date), 6);
    }

    private long next(String key) {
        return sequenceService.next(key);
    }

    private LocalDate today() {
        return LocalDate.now(clock);
    }

    private static String pad(long value, int width) {
        String s = Long.toString(value);
        if (s.length() > width) {
            throw new IllegalStateException(
                    "ID counter overflow: " + value + " does not fit in " + width + " digits");
        }
        return "0".repeat(width - s.length()) + s;
    }
}