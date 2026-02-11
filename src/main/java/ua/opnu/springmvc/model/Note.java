package ua.opnu.springmvc.model;

import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Note {

    private long id;

    private String title;

    private String content;
}