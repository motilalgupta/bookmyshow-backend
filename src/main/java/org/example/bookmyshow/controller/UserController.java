    package org.example.bookmyshow.controller;

    import jakarta.validation.Valid;
    import org.example.bookmyshow.dto.UserDto;
    import org.example.bookmyshow.service.UserService;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.http.HttpStatus;
    import org.springframework.http.ResponseEntity;
    import org.springframework.web.bind.annotation.*;

    @RestController
    @RequestMapping("/api/users")
    public class UserController {

        @Autowired
        private UserService userService;

        @PostMapping
        public ResponseEntity<UserDto> createUser(@Valid @RequestBody UserDto userDto){
            return new ResponseEntity<>(userService.createUser(userDto), HttpStatus.CREATED);
        }
        @GetMapping("/{id}")
        public ResponseEntity<UserDto> getUserById(@PathVariable Long id){
            return ResponseEntity.ok(userService.getUserById(id));
        }
        @GetMapping("/email/{email}")
        public ResponseEntity<UserDto> getUserByEmail(@PathVariable String email){
            return ResponseEntity.ok(userService.getUserByEmail(email));
        }
        @PutMapping("/{id}")
        public ResponseEntity<UserDto> updateUser(@PathVariable Long id, @Valid @RequestBody UserDto userDto){
            return ResponseEntity.ok(userService.updateUser(id,userDto));
        }
        @DeleteMapping("/{id}")
        public ResponseEntity<Void> deleteUser(@PathVariable Long id){
            userService.deleteUser(id);
            return ResponseEntity.noContent().build();
        }
    }
