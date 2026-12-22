package org.altbankapi.k48.user.service;


import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.altbankapi.k48.common.dto.PageResponse;
import org.altbankapi.k48.common.dto.exception.ResourceNotFoundException;
import org.altbankapi.k48.common.service.Keys;
import org.altbankapi.k48.user.dto.request.UserFilter;
import org.altbankapi.k48.user.dto.response.UserDto;
import org.altbankapi.k48.user.mapper.UserMapper;
import org.altbankapi.k48.user.repository.BankUserRepository;
import org.altbankapi.k48.user.repository.spec.BankUserSpecifications;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

/** Bank users (UTILISATEUR). */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    private final BankUserRepository users;

    /** One bank user by user code. */
    public UserDto getUser(String userCode) {
        String code = Keys.require(userCode, "userCode");
        return users.findById(code).map(UserMapper::toUserDto)
                .orElseThrow(() -> new ResourceNotFoundException("User", code));
    }

    /** Filtered, paged user list (name, branch, suspended flag; all optional). */
    public PageResponse<UserDto> searchUsers(UserFilter filter, Pageable pageable) {
        return PageResponse.of(users.findAll(BankUserSpecifications.from(filter), pageable), UserMapper::toUserDto);
    }
}
