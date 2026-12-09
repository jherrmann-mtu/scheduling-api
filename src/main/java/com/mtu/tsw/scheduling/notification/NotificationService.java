package com.mtu.tsw.scheduling.notification;

import org.springframework.stereotype.Service;

import com.mtu.tsw.scheduling.schedule.AppointmentEntity;
import com.mtu.tsw.scheduling.user.UserEntity;

import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.SimpleMailMessage;

@Service 
public class NotificationService {
    
        private JavaMailSender mailSender;
    public void sendEditNotification(AppointmentEntity before, AppointmentEntity after) {
        simpleMailMessage message = new simpleMailMessage();
        LocalDateTime appointmentTime = after.getStart();
        string amPM;
        if (appointmentTime.getHour() > 12) {
            amPM = "PM";
        } else {
            amPM = "AM";
        }   
    String location = after.getLocation();
        int hour = appointmentTime.get(chronoField.HOUR_OF_AMPM);
        message.setFrom("noreply@scheduling.com");
        message.setTo(after.getGuest().getEmail());
        message.setSubject("Appointment Updated");
        message.setText("Your appointment has been updated to " + hour + " " + amPM + " at " + location + "." );
        mailSender.send(message);
    }

    public void sendCreateNotification(AppointmentEntity appointment) {
        simpleMailMessage message = new simpleMailMessage();
        LocalDateTime appointmentTime = appointment.getStart();
        string amPM;
        if (appointmentTime.getHour() > 12) {
            amPM = "PM";
        } else {
            amPM = "AM";
        }
        String location = appointment.getLocation();
        int hour = appointmentTime.get(chronoField.HOUR_OF_AMPM);
        message.setFrom("noreply@scheduling.com");
        message.setTo(appointment.getGuest().getEmail());
        message.setSubject("Appointment Created");
        message.setText("You have a new appointment at " + hour + " " + amPM + " at " + location + "." );
        mailSender.send(message);
    }

    public void sendHostCancelNotification(AppointmentEntity appointment) {
simpleMailMessage message = new simpleMailMessage();
        LocalDateTime appointmentTime = appointment.getStart();
        string amPM;
        if (appointmentTime.getHour() > 12) {
            amPM = "PM";
        } else {
            amPM = "AM";
        }
        String location = appointment.getLocation();
        int hour = appointmentTime.get(chronoField.HOUR_OF_AMPM);
        message.setFrom("noreply@scheduling.com");
        message.setTo(appointment.getHost().getEmail());
        message.setSubject("Appointment Cancelled");
        message.setText("Your appointment at " + hour + " " + amPM + " at " + location + " has been cancelled." );
        mailSender.send(message);
    }

    public void sendGuestCancelNotification(AppointmentEntity appointment, UserEntity cancelUser) {
        
        simpleMailMessage message = new simpleMailMessage();
        LocalDateTime appointmentTime = appointment.getStart();
        string amPM;
        if (appointmentTime.getHour() > 12) {
            amPM = "PM";
        } else {
            amPM = "AM";
        }
        String location = appointment.getLocation();
        int hour = appointmentTime.get(chronoField.HOUR_OF_AMPM);
        message.setFrom("noreply@scheduling.com");
        message.setTo(cancelUser.getEmail());
        message.setSubject("Appointment Cancelled");
        message.setText("Your appointment at " + hour + " " + amPM + " at " + location + " has been cancelled." );
        mailSender.send(message);
    }

    public void sendGuestReminderNotification(AppointmentEntity appointment, UserEntity guest) {
        simpleMailMessage message = new simpleMailMessage();
        LocalDateTime appointmentTime = appointment.getStart();
        string amPM;
        if (appointmentTime.getHour() > 12) {
            amPM = "PM";
        } else {
            amPM = "AM";
        }
        String location = appointment.getLocation();
        int hour = appointmentTime.get(chronoField.HOUR_OF_AMPM);
        message.setFrom("noreply@scheduling.com");
        message.setTo(guest.getEmail());
        message.setSubject("Appointment Reminder");
        message.setText("You have an upcoming appointment at " + hour + " " + amPM + " at " + location + "." );
        mailSender.send(message);
    }

}
