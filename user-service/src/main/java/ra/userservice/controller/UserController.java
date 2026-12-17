package ra.userservice.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@Slf4j
public class UserController {

    @GetMapping
    public ResponseEntity<List<String>> getUsers() {
        List<String> users = List.of("User 1", "User 2", "User 3");
        log.info("users: {} - trace.id {}", users, MDC.get("trace.id"));
        log.warn("Warning - get all users: {}", users);
        return ResponseEntity.ok(users);
    }

//    @PostMapping("/message")
//    public ResponseEntity<String> sendMessage(@RequestBody DataSend dataSend) {
//        sendMessage.sendMessage(dataSend.getName()+": "+dataSend.getMessage());
//        return ResponseEntity.ok("Đã gửi tin nhắn");
//    }
}
