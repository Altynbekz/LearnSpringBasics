package spring.code.project.learning.service;

import spring.code.project.learning.DTO.UserRequestDto;
import spring.code.project.learning.DTO.UserResponseDto;

import java.util.List;


public interface IUserService {

    void addUser(UserRequestDto requestDto);
    void updateUser(UserRequestDto requestDto);
    boolean deleteUser(Long id);

    //query methods
    List<UserResponseDto> getAllUsers();
    UserResponseDto getUserById(Long id);
    UserResponseDto getUserByBarcode(Long barcode);
    UserResponseDto getUserByName(String name);
}
