package Service.impl;

import Service.LoginService;
import model.entity.UsersEntity;
import repository.LoginRepository;

public class LoginServiceImpl implements LoginService {

    LoginRepository loginRepository = new LoginRepository();

    @Override
    public boolean checkLoginDetails(String userName, String password){
        UsersEntity usersEntity = loginRepository.checkUserNameandPassword(userName, password);

        if(usersEntity.getUsername().equals(userName) & usersEntity.getPassword().equals(password)){
            return true;
        }

        return false;
    }

    public void sampleMethods(){

    }
}

