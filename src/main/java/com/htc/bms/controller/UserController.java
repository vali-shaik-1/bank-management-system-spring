package com.htc.bms.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.htc.bms.dto.request.UserRequestDTO;
import com.htc.bms.dto.response.UserResponseDTO;
import com.htc.bms.entity.User;
import com.htc.bms.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

	@Autowired
	UserService userService;

	@GetMapping
	public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
		List<UserResponseDTO> users = userService.getAllUsers();
		if (users.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
		return new ResponseEntity<>(users, HttpStatus.OK);
	}

	@GetMapping("/me")
	public ResponseEntity<UserResponseDTO> getCurrentUser() {

		return ResponseEntity.ok(userService.getCurrentUser());
	}

	@GetMapping("/id/{id}")
	public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long id) {
		Optional<UserResponseDTO> userOpt = Optional.ofNullable(userService.getUserById(id));

		return userOpt.map(user -> new ResponseEntity<>(user, HttpStatus.OK))
				.orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteUserById(@PathVariable Long id) {

		userService.deleteUser(id);

		return ResponseEntity.noContent().build();
	}

	@PostMapping
	public ResponseEntity<UserResponseDTO> saveUser(@Valid @RequestBody UserRequestDTO requestDTO) {
		UserResponseDTO savedUser = userService.saveUser(requestDTO);
		return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
	}

	@PutMapping("/{id}")
	public ResponseEntity<UserResponseDTO> updateUser(@RequestBody UserRequestDTO requestDTO, @PathVariable Long id) {
		UserResponseDTO updatedUser = userService.updateUser(id, requestDTO);
		if (updatedUser != null)
			return new ResponseEntity<>(updatedUser, HttpStatus.OK);
		else
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}

	@PostMapping("/{userId}/roles/{roleId}")
	public ResponseEntity<String> assignRoleToUser(@PathVariable Long userId, @PathVariable Long roleId) {
		userService.assignRoleToUser(userId, roleId);
		return ResponseEntity.ok("Role assigned successfully");
	}
}

/*
 * 
 * // GET all users
 * 
 * @GetMapping public ResponseEntity<List<User>> getAllUsers() { List<User>
 * users = service.getAllUsers(); if (users.isEmpty()) { return new
 * ResponseEntity<>(HttpStatus.NO_CONTENT); } return new ResponseEntity<>(users,
 * HttpStatus.OK); }
 * 
 * // GET user by ID
 * 
 * @GetMapping("/{id}") public ResponseEntity<User> getUserById(@PathVariable
 * Long id) { Optional<User> userOpt = service.getUserById(id); return userOpt
 * .map(user -> new ResponseEntity<>(user, HttpStatus.OK)) .orElse(new
 * ResponseEntity<>(HttpStatus.NOT_FOUND)); }
 * 
 * // DELETE user by ID
 * 
 * @DeleteMapping("/{id}") public ResponseEntity<String>
 * deleteUserById(@PathVariable Long id) { String result =
 * service.deleteUser(id); if (result.contains("success")) { return new
 * ResponseEntity<>(result, HttpStatus.OK); } else { return new
 * ResponseEntity<>(result, HttpStatus.NOT_FOUND); } }
 * 
 * // CREATE new user
 * 
 * @PostMapping public ResponseEntity<User> saveUser(@RequestBody User user) {
 * User savedUser = service.saveUser(user); return new
 * ResponseEntity<>(savedUser, HttpStatus.CREATED); }
 * 
 * // UPDATE user by ID
 * 
 * @PutMapping("/{id}") public ResponseEntity<User> updateUser(@RequestBody User
 * user, @PathVariable Long id) { User updatedUser = service.updateUser(id,
 * user); if (updatedUser != null) { return new ResponseEntity<>(updatedUser,
 * HttpStatus.OK); } else { return new ResponseEntity<>(HttpStatus.NOT_FOUND); }
 * }
 */

/*
 * @GetMapping public List<User> getAllUsers() { List<User> users =
 * service.getAllUsers(); return service.getAllUsers(); }
 * 
 * @GetMapping("/{id}") public User getAllUserById(@PathVariable long id) {
 * return service.getUserById(id); }
 * 
 * @DeleteMapping("/{id}") public String deleteUserById(@PathVariable long id) {
 * return service.deleteUser(id); }
 * 
 * @PostMapping public User saveUser(@RequestBody User user) { return
 * service.saveUser(user); }
 * 
 * @PutMapping("/{id}") public User updateUser(@RequestBody User
 * user, @PathVariable long id) { return service.updateUser(id, user); }
 */