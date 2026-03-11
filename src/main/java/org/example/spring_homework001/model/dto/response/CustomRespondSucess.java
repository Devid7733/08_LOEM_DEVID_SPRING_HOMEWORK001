package org.example.spring_homework001.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class CustomRespondSucess {
    private boolean respondStatus;
    private String respondMessage;
    private String bodyStatus;
    private Object payload;
    private LocalDateTime timestamp;
}
