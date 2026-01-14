package com.email.generator.write;

import lombok.Data;

@Data
public class EmailRequest {
    private String emailContent;
    private String tone;

}
