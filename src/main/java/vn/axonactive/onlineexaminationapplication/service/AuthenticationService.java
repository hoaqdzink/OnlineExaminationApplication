package vn.axonactive.onlineexaminationapplication.service;

import vn.axonactive.onlineexaminationapplication.dto.request.AuthenticationRequest;
import vn.axonactive.onlineexaminationapplication.dto.request.IntrospecRequest;
import vn.axonactive.onlineexaminationapplication.dto.request.LogoutRequest;
import vn.axonactive.onlineexaminationapplication.dto.request.RefreshTokenRequest;
import vn.axonactive.onlineexaminationapplication.dto.response.AuthenticationResponse;
import vn.axonactive.onlineexaminationapplication.dto.response.UserResponse;
import vn.axonactive.onlineexaminationapplication.exception.AuthenticationNotFoundException;

public interface AuthenticationService {
    boolean authenticate(AuthenticationRequest request) throws AuthenticationNotFoundException;

    void logout(LogoutRequest request);

    AuthenticationResponse login(AuthenticationRequest request) throws AuthenticationNotFoundException;

    AuthenticationResponse refreshToken(RefreshTokenRequest request) throws AuthenticationNotFoundException;

    boolean introspect(IntrospecRequest request) throws AuthenticationNotFoundException;
}
