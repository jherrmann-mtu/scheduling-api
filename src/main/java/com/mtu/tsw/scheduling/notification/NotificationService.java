package com.mtu.tsw.scheduling.notification;

import org.springframework.stereotype.Service;

import com.mtu.tsw.scheduling.schedule.AppointmentEntity;
import com.mtu.tsw.scheduling.user.UserEntity;
import com.mtu.tsw.scheduling.user.UserRepository;

import org.springframework.mail.javamail.JavaMailSender;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.temporal.ChronoField;

import org.springframework.mail.SimpleMailMessage;

@Service 
public class NotificationService {
    
    private final JavaMailSender mailSender;
    private final UserRepository userRepo;

    public NotificationService(UserRepository userRepo, JavaMailSender sender) {
        this.userRepo = userRepo;
        this.mailSender = sender;
    }


    public void sendEditNotification(AppointmentEntity before, AppointmentEntity after) {
        SimpleMailMessage message = new SimpleMailMessage();
        LocalDateTime appointmentTime = LocalDateTime.ofEpochSecond(after.getStart(), 0, ZoneOffset.of("-5"));
        String amPM;
        if (appointmentTime.getHour() > 12) {
            amPM = "PM";
        } else {
            amPM = "AM";
        }   
        String location = after.getLocation();
        int hour = appointmentTime.get(ChronoField.HOUR_OF_AMPM);

        for (var guestID : after.getGuests()) {
            var guest = userRepo.findById(guestID);
            if (guest.isEmpty())
                continue;
            String email = guest.get().getEmail();

            if (email == null || email.isBlank())
                continue;

            message.setFrom("noreply@scheduling.com");
            message.setTo(email);
            message.setSubject("Appointment Updated");
            message.setText("Your appointment, " + after.getName() + ", has been updated to " + hour + " " + amPM + " at " + location + "." );
            mailSender.send(message);   
        }
    }

    public void sendCreateNotification(AppointmentEntity appointment) {
        SimpleMailMessage message = new SimpleMailMessage();
        LocalDateTime appointmentTime = LocalDateTime.ofEpochSecond(appointment.getStart(), 0, ZoneOffset.of("-5"));
        String amPM;
        if (appointmentTime.getHour() > 12) {
            amPM = "PM";
        } else {
            amPM = "AM";
        }
        String location = appointment.getLocation();
        int hour = appointmentTime.get(ChronoField.HOUR_OF_AMPM);

        for (var guestID : appointment.getGuests()) {
            var guest = userRepo.findById(guestID);
            if (guest.isEmpty())
                continue;
            String email = guest.get().getEmail();

            if (email == null || email.isBlank())
                continue;

            message.setFrom("noreply@scheduling.com");
            message.setTo(email);
            message.setSubject("Appointment Created");
            message.setText("You have a new appointment at " + hour + " " + amPM + " at " + location + "." );
            mailSender.send(message);
        }
    }

    public void sendHostCancelNotification(AppointmentEntity appointment) {
        SimpleMailMessage message = new SimpleMailMessage();
        LocalDateTime appointmentTime = LocalDateTime.ofEpochSecond(appointment.getStart(), 0, ZoneOffset.of("-5"));
        String amPM;
        if (appointmentTime.getHour() > 12) {
            amPM = "PM";
        } else {
            amPM = "AM";
        }
        int hour = appointmentTime.get(ChronoField.HOUR_OF_AMPM);

        var host = userRepo.findById(appointment.getHost());
            if (host.isEmpty()) {
                System.out.println("couldnt find host");
                return;
            }
                
            String email = host.get().getEmail();

            if (email == null || email.isBlank()) {
                System.out.println("host email is bad");
                return;
            }
                
            System.out.println("host email is:" + email);

        message.setFrom("noreply@scheduling.com");
        message.setTo(email);
        message.setSubject("Appointment Cancelled");
        message.setText("Your appointment, " + appointment.getName() + ", at " + hour + " " + amPM + " has been cancelled." );
        mailSender.send(message);
    }

    public void sendGuestCancelNotification(AppointmentEntity appointment, UserEntity cancelUser) {
        SimpleMailMessage message = new SimpleMailMessage();
        LocalDateTime appointmentTime = LocalDateTime.ofEpochSecond(appointment.getStart(), 0, ZoneOffset.of("-5"));
        String amPM;
        if (appointmentTime.getHour() > 12) {
            amPM = "PM";
        } else {
            amPM = "AM";
        }
        int hour = appointmentTime.get(ChronoField.HOUR_OF_AMPM);

        for (var guestID : appointment.getGuests()) {
            var guest = userRepo.findById(guestID);
            if (guest.isEmpty())
                continue;
            String email = guest.get().getEmail();

            if (email == null || email.isBlank())
                continue;

            message.setFrom("noreply@scheduling.com");
            message.setTo(email);
            message.setSubject("Appointment Cancelled");
            message.setText("Your appointment, " + appointment.getName() + ", at " + hour + " " + amPM + " has been cancelled." );
            mailSender.send(message);
        }   
        
    }

    public void sendGuestJoinNotification(AppointmentEntity appointment, UserEntity joinUser) {}

}