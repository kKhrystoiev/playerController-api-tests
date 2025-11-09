package com.playercontroller.api.dataproviders;

import com.playercontroller.api.constants.ApiConstants;
import com.playercontroller.api.models.enums.Gender;
import com.playercontroller.api.models.enums.Role;
import com.playercontroller.api.utils.RandomDataGenerator;
import org.testng.annotations.DataProvider;

public class PlayerDataProvider {

    @DataProvider(name = "validRoles")
    public Object[][] validRoles() {
        return new Object[][]{
              {Role.SUPERVISOR},
              {Role.ADMIN},
              {Role.USER}
        };
    }

    @DataProvider(name = "validEditorRoles")
    public Object[][] validEditorRoles() {
        return new Object[][]{
              {Role.SUPERVISOR},
              {Role.ADMIN}
        };
    }

    @DataProvider(name = "invalidSelfDeletionRoles")
    public Object[][] invalidSelfDeletionRoles() {
        return new Object[][]{
              {Role.ADMIN},
              {Role.USER}
        };
    }

    @DataProvider(name = "invalidRoles")
    public Object[][] invalidRoles() {
        return new Object[][]{
              {Role.SUPERVISOR, "supervisor role not allowed for players"},
              {"invalid", "invalid role string"},
              {"", "empty role"},
              {null, "null role"}
        };
    }

    @DataProvider(name = "validGenders")
    public Object[][] validGenders() {
        return new Object[][]{
              {Gender.MALE},
              {Gender.FEMALE}
        };
    }

    @DataProvider(name = "invalidGenders")
    public Object[][] invalidGenders() {
        return new Object[][]{
              {"other", "Not existing gender"},
              {"", "empty gender"}
        };
    }

    @DataProvider(name = "validAges")
    public Object[][] validAges() {
        return new Object[][]{
              {ApiConstants.MIN_AGE, "minimum age"},
              {ApiConstants.MAX_AGE, "maximum age"},
              {25, "middle age"}
        };
    }

    @DataProvider(name = "invalidAges")
    public Object[][] invalidAges() {
        return new Object[][]{
              {ApiConstants.MIN_AGE - 1, "below minimum"},
              {ApiConstants.MAX_AGE + 1, "above maximum"},
              {0, "zero age"},
              {null, "empty age"},
              {100, "too old"}
        };
    }

    @DataProvider(name = "validPasswords")
    public Object[][] validPasswords() {
        return new Object[][]{
              {RandomDataGenerator.randomStringWithDigits(ApiConstants.MIN_PASSWORD_LENGTH),
                    "letters and numbers - 7 chars"},
              {RandomDataGenerator.randomStringWithDigits(ApiConstants.MAX_PASSWORD_LENGTH),
                    "letters and numbers - 16 chars"},
              {RandomDataGenerator.randomStringWithDigits(ApiConstants.MIN_PASSWORD_LENGTH,
                    ApiConstants.MAX_PASSWORD_LENGTH), "letters and numbers - 16 chars"},
        };
    }

    @DataProvider(name = "invalidPasswords")
    public Object[][] invalidPasswords() {
        return new Object[][]{
              {RandomDataGenerator.randomStringWithDigits(ApiConstants.MIN_PASSWORD_LENGTH - 1),
                    "too short - 6 chars"},
              {RandomDataGenerator.randomStringWithDigits(ApiConstants.MAX_PASSWORD_LENGTH + 1),
                    "too long - 16 chars"},
              {"", "empty"},
              {"!@#$%^&", "special symbols - 7 chars"},
              {RandomDataGenerator.randomString(ApiConstants.MIN_PASSWORD_LENGTH),
                    "only letters - 7 chars"},
              {RandomDataGenerator.randomNumber(ApiConstants.MAX_PASSWORD_LENGTH).toString(),
                    "only numbers - 15 chars"},
        };
    }

    @DataProvider(name = "invalidPlayerIDs")
    public Object[][] invalidPlayerIDs() {
        return new Object[][]{
              {Long.MAX_VALUE, "Maximum long value"},
              {-1L, "Negative id"}
        };
    }
}