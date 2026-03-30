package com.example.GrowKart.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class Emailservice {

	@Autowired
	private JavaMailSender javaMailSender;

	@Async
	public void sendEmail(String toEmail,String subject,String message)
	{
	SimpleMailMessage mailMessage=new SimpleMailMessage();
	mailMessage.setTo(toEmail);
	mailMessage.setSubject(subject);
	mailMessage.setText(message);
	mailMessage.setFrom("rajbhosle201@gmail.com");
	javaMailSender.send(mailMessage);

	}

	public void sendOtp(String email, String otp) {
		// TODO Auto-generated method stub
		try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(email);
            message.setSubject("Your OTP for Password Reset");
            message.setText("Your OTP for password reset is: " + otp + "\n\nThis OTP is valid for 5 minutes.");

            javaMailSender.send(message);
            System.out.println("OTP sent to " + email);
        } catch (Exception e) {
            System.out.println("Error sending OTP email: " + e.getMessage());
            e.printStackTrace();
        }
    }
	}

	



