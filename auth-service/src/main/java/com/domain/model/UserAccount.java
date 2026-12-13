package com.domain.model;

import com.domain.enums.UserStatus;
import com.domain.service.PasswordHasher;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;

public class UserAccount {

    private UUID id;
    private String hashPassword;

    private static final int MAX_FAILED_ATTEMPTS = 3;
    private static final Duration LOCKED_DURATION = Duration.ofMinutes(10);

    private String firstName;
    private String middleName;
    private String lastName;

    private String addressLine1;
    private String addressLine2;

    private String email;

    private String phoneNumber1;
    private String phoneNumber2;

//    private Status status;
    private boolean mfaEnabled;

    private Instant lockedUntil;
    private int failedAttempts;

    public UserAccount() {
        // empty constructor now
    }

    UserAccount(String firstName, String middleName, String lastName, String addressLine1, String addressLine2, String email, String phoneNumber1, String phoneNumber2){
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.addressLine1 = addressLine1;
        this.addressLine2 = addressLine2;
        this.email = email;
        this.phoneNumber1 = phoneNumber1;
        this.phoneNumber2 = phoneNumber2;

    }


    // when user already exits
    public UserAccount(UUID id,String firstName, String middleName, String lastName, String addressLine1, String addressLine2, String phoneNumber1,String phoneNumber2, String email, String hashPassword, int failedAttempts, boolean mfaEnabled, Instant lockedUntil){

        this.id = id;
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.addressLine1 = addressLine1;
        this.addressLine2 = addressLine2;
        this.phoneNumber1 = phoneNumber1;
        this.phoneNumber2 = phoneNumber2;
        this.email = email;
        this.hashPassword = hashPassword;
        this.failedAttempts = failedAttempts;
        this.mfaEnabled = mfaEnabled;
        this.lockedUntil = lockedUntil;

    }

    // for new user
    public UserAccount(UUID id, String email, String hashPassword, int failedAttempts, boolean mfaEnabled, Instant lockedUntil){

        this.id = id;
        this.email = email;
        this.hashPassword = hashPassword;
        this.failedAttempts = failedAttempts;
        this.mfaEnabled = mfaEnabled;
        this.lockedUntil = lockedUntil;

    }

    // for setting mfa boolean either true or false
    public void enableMfa(){
        this.mfaEnabled = true;
    }

    public void  disableMfa(){
        this.mfaEnabled = false;
    }

    // for registering user when they sign up at first
    public static UserAccount signUp(
            String firstName,
            String middleName,
            String lastName,
            String addressLine1,
            String addressLine2,
            String email,
            String phoneNumber1,
            String phoneNumber2,
            boolean mfaEnabled,
            String password,
            PasswordHasher hasher
    ) {
        PasswordPolicy.validatePassword(password);

        return new UserAccount(
                null,                       // id
                firstName,
                middleName,
                lastName,
                addressLine1,
                addressLine2,
                phoneNumber1,
                phoneNumber2,
                email,
                hasher.hashPassword(password),
                0,                          // failedAttempts
                mfaEnabled,
                null                        // lockedUntil
        );
    }

    public static UserAccount signUp(String email, String rawPassword, int failedAttempts, boolean mfaEnabled, Instant lockedUntil, PasswordHasher passwordHasher){
            PasswordPolicy.validatePassword(rawPassword);
            return new UserAccount(
                    UUID.randomUUID(),
                    email,
                    passwordHasher.hashPassword(rawPassword),
                    0,
                    false,
                    null
            );
    }

    // domain rule to check if for max password attempts
    public UserStatus checkForLocked(String rawPassword, PasswordHasher hasher, Instant now){
        if(isLocked(now)){
         return  UserStatus.LOCKED;
        }
        if(lockedUntil != null){
            lockedUntil = null;
            failedAttempts = 0;
        }
        if(hasher.matchesPassword(rawPassword, hashPassword)){
            lockedUntil = null;
            failedAttempts = 0;
            return UserStatus.SUCCESS;
        }

        failedAttempts++;
        if(failedAttempts >= MAX_FAILED_ATTEMPTS){
            lockedUntil= now.plus(LOCKED_DURATION);
            failedAttempts = 0;
            return UserStatus.LOCKED;
        }
        return UserStatus.INVALID_CREDENTIALS;

    }

    public boolean isLocked(Instant now){
        return lockedUntil !=null && now.isBefore(lockedUntil);
    }


    // Getters and Setters

    public UUID getId(){
        return id;
    }

    public void setId(UUID id){
        this.id = id;
    }

    public String getHashPassword(){
        return hashPassword;
    }

    public void setHashPassword(String hashPassword){
        this.hashPassword = hashPassword;
    }

    public Instant getLockedUntil(){
        return lockedUntil;
    }

    public void setLockedUntil(Instant lockedUntil) {
        this.lockedUntil = lockedUntil;
    }


    public int setFailedAttempts(){
        return failedAttempts;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getAddressLine1() {
        return addressLine1;
    }

    public void setAddressLine1(String addressLine1) {
        this.addressLine1 = addressLine1;
    }

    public String getAddressLine2() {
        return addressLine2;
    }

    public void setAddressLine2(String addressLine2) {
        this.addressLine2 = addressLine2;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber1() {
        return phoneNumber1;
    }

    public void setPhoneNumber1(String phoneNumber1) {
        this.phoneNumber1 = phoneNumber1;
    }

    public String getPhoneNumber2() {
        return phoneNumber2;
    }

    public void setPhoneNumber2(String phoneNumber2) {
        this.phoneNumber2 = phoneNumber2;
    }

//    public Status getStatus() {
//        return status;
//    }
//
//    public void setStatus(Status status) {
//        this.status = status;
//    }

    public boolean isMfaEnabled() {
        return mfaEnabled;
    }

    public void setMfaEnabled(boolean mfaEnabled) {
        this.mfaEnabled = mfaEnabled;
    }

}
