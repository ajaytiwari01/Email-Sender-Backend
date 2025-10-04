package com.emailsenderapp.helper;

import java.util.List;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder




public class Message {

    private String from;

    private String content;

    private List<String> files;

    private String subject;
}
