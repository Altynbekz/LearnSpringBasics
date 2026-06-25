package spring.code.project.learning.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import spring.code.project.learning.DTO.UserRequestDto;
import spring.code.project.learning.DTO.UserResponseDto;
import spring.code.project.learning.InterfaceService.IUserService;

import java.util.List;
import java.util.Map;

@RestController
@AllArgsConstructor
@RequestMapping("/users")
public class TestController {
    private final IUserService userService; //
    // for loose coupling;

    @GetMapping("/test")
    public UserResponseDto test(){
        return new UserResponseDto(1L,"240577", "Altynbek", "Zhanibek", 1);
    }

    @GetMapping
    public List<UserResponseDto> getAllUsers(){
        return userService.getAllUsers();
    }

    @GetMapping("id/{id}")
    public ResponseEntity<UserResponseDto> getUserById(@PathVariable Long id){
        UserResponseDto user = userService.getUserById(id);
        if (user != null) {
            return ResponseEntity.ok(user);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("barcode/{barcode}")
    public ResponseEntity<UserResponseDto> getUserByBarcode(@PathVariable String barcode){
         UserResponseDto user = userService.getUserByBarcode(barcode);
        if (user != null) {
            return ResponseEntity.ok(user);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("name/{name}")
    public ResponseEntity<List<UserResponseDto>> getUserByName(@PathVariable String name){
        List<UserResponseDto> user = userService.getUserByName(name);
        if (user != null) {
            return ResponseEntity.ok(user);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Void> addUser(@Valid @RequestBody UserRequestDto testDto){
        userService.addUser(testDto);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateUser(@RequestBody UserRequestDto requestDto, @PathVariable Long id){
        userService.updateUser(requestDto, id);
        return ResponseEntity.ok("Updated");
    }

    @PutMapping("/partial/{id}")
    public ResponseEntity<Boolean> partialUpdateUser(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
        boolean updated = userService.partialUpdateUser(id, updates);
        if (updated) {
            return ResponseEntity.ok(true);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id){
        boolean deleted = userService.deleteUser(id);
        if (deleted) {
            return ResponseEntity.ok("User deleted successfully");
        } else {
            return ResponseEntity.notFound().build();
        }
    }


}
