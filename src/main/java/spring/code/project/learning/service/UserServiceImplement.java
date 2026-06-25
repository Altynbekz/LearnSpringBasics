package spring.code.project.learning.service;

import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;
import spring.code.project.learning.DTO.UserRequestDto;
import spring.code.project.learning.DTO.UserResponseDto;
import spring.code.project.learning.InterfaceService.IUserService;
import spring.code.project.learning.entities.UserEntities;
import spring.code.project.learning.repositry.UserRepository;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
@AllArgsConstructor
public class UserServiceImplement implements IUserService {

    private final UserRepository repository;
    private final ModelMapper mapper; //Always create a Bean before adding smthng

    private boolean existsByBarcode(String barcode) {
        return repository.findByBarcode(barcode).isPresent();
    }

    @Override
    public void addUser(UserRequestDto requestDto) {
        //adding logic
        if (existsByBarcode(requestDto.getBarcode())) {
            throw new IllegalArgumentException("User with barcode " + requestDto.getBarcode() + " already exists.");
        }
        UserEntities entities = mapper.map(requestDto, UserEntities.class);
        repository.save(entities);
    }

    @Override
    public void updateUser(UserRequestDto requestDto, Long id) {
        UserEntities entities = repository.findById(id).orElseThrow(()
                -> new NoSuchElementException("User not found with id: " + id));

        mapper.map(requestDto, entities);
        repository.save(entities);

    }

    @Override
    public boolean deleteUser(Long id) {
        if(!existsById(id)) {
            throw new NoSuchElementException("User not found with id: " + id);
        }
        repository.deleteById(id);
        return true;
    }

    private boolean existsById(Long id) {
        return repository.existsById(id);
    }

    @Override
    public boolean partialUpdateUser(Long id, Map<String, Object> updates) {
        boolean isUpdated = false;
        boolean exists = repository.existsById(id);
        UserEntities entities = repository.findById(id).orElse(null);

        if(entities == null) {
            throw new NoSuchElementException("User not found with id: " + id);}

        if(exists) {
            updates.forEach((key, value) -> {
                        Field field = ReflectionUtils.findField(UserEntities.class, key);
                        if (field != null) {
                            field.setAccessible(true);
                            ReflectionUtils.setField(field, entities, value);}});
            isUpdated = true;
            repository.save(entities);
        }
        return isUpdated;}

    @Override
    public List<UserResponseDto> getAllUsers() {
        return repository.findAll().stream().
                map(user -> mapper.map(user, UserResponseDto.class)).
                toList();
    }//useless calling an error

    @Override
    public UserResponseDto getUserById(Long id) {
        UserEntities entities = repository.findById(id).orElseThrow(()
                -> new NoSuchElementException("User not found with id: " + id));
        return mapper.map(entities, UserResponseDto.class);
    }

    @Override
    public UserResponseDto getUserByBarcode(String barcode) {
        UserEntities entities = repository.
                findByBarcode(barcode).
                orElseThrow(()
                        -> new NoSuchElementException("User not found with barcode: " + barcode));
        return mapper.map(entities, UserResponseDto.class);
    }

    @Override
    public List<UserResponseDto >getUserByName(String name) {
        List<UserEntities> entities = repository.findByName(name);

        if(!entities.isEmpty()){
            return entities.stream().
                    map(user -> mapper.map(user, UserResponseDto.class))
                    .toList();
        }

        throw new NoSuchElementException("User not found with name: " + name);
    }

}
