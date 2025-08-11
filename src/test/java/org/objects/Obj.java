package org.objects;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class Obj {
    private int id;
    private String name;
    private Data data;

    public Obj(String name, Data data) {
    }
}
