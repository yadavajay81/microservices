package com.ajaybank.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Schema(
        name = "Response",
        description = "Schema to hold generic response information"
)
public class ResponseDto {

    @Schema(
            description = "Status code of response"
    )
    private String statusCode;

    @Schema(
            description = "Status message of response"
    )
    private String statusMsg;
}
