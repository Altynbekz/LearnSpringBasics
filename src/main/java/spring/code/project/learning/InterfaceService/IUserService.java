package spring.code.project.learning.InterfaceService;

import spring.code.project.learning.DTO.UserRequestDto;
import spring.code.project.learning.DTO.UserResponseDto;

import java.util.List;
import java.util.Map;


public interface IUserService {

    void addUser(UserRequestDto requestDto);
    void updateUser(UserRequestDto requestDto, Long id);
    boolean deleteUser(Long id);
    boolean partialUpdateUser(Long id, Map<String, Object> updates);

    //query methods
    List<UserResponseDto> getAllUsers();
    UserResponseDto getUserById(Long id);
    UserResponseDto getUserByBarcode(String barcode);
    List<UserResponseDto> getUserByName(String name);

}
