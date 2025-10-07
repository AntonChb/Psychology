package programm.controller;

import programm.service.impl.PsyServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/psy")
@RequiredArgsConstructor
public class PsyController {

    private final PsyServiceImpl psyService;

    @PostMapping(value = "/request2")
    @Operation(operationId = "Запрос психологу")
    public String getRequest2(
            @RequestParam(required = true, value = "request") String request) {

        if (request != null) {
            return request;
        }

        return "asd";
    }
}
