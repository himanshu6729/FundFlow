package com.project.security;

import com.project.entities.User;

public interface CurrentUser {

    User getLoggedInUser();
}