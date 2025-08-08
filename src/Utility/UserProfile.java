/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Utility;

/**
 *
 * @author kumar
 */
public class UserProfile {
    public static String userId;
    public static String userName;
    public static String UserType;

    public static String getUserId() {
        return userId;
    }

    public static void setUserId(String userId) {
        UserProfile.userId = userId;
    }

    public static String getUserName() {
        return userName;
    }

    public static void setUserName(String userName) {
        UserProfile.userName = userName;
    }

    public static String getUserType() {
        return UserType;
    }

    public static void setUserType(String UserType) {
        UserProfile.UserType = UserType;
    }
}
