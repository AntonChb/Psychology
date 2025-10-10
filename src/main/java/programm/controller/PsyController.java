package programm.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import programm.service.PsyService;

@Slf4j
@RestController
@RequestMapping("/psy")
@RequiredArgsConstructor
public class PsyController {

    private final PsyService psyService;

    @PostMapping(value = "/request1")
    @Operation(operationId = "Запрос психологу")
    public String getRequest1(
            @RequestParam(required = true, value = "request") String request) {
        psyService.getRequest(request);

        return "asd";
    }

    @PostMapping(value = "/request_psy")
    @Operation(operationId = "Запрос психологу")
    public String getRequestPsy(
            @RequestParam(required = true, value = "request") String request) {

        return psyService.getRequestPsy(request);
    }
}
