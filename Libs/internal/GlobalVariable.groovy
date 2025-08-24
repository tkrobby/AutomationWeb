package internal

import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.main.TestCaseMain


/**
 * This class is generated automatically by Katalon Studio and should not be modified or deleted.
 */
public class GlobalVariable {
     
    /**
     * <p></p>
     */
    public static Object BASE_URL
     
    /**
     * <p></p>
     */
    public static Object BASIC_USERNAME
     
    /**
     * <p></p>
     */
    public static Object BASIC_PASSWORD
     
    /**
     * <p>Profile TEST : Indones1@</p>
     */
    public static Object PASSWORD
     
    /**
     * <p></p>
     */
    public static Object RANDOM_EMAIL_REGISTER
     

    static {
        try {
            def selectedVariables = TestCaseMain.getGlobalVariables("default")
			selectedVariables += TestCaseMain.getGlobalVariables(RunConfiguration.getExecutionProfile())
    
            BASE_URL = selectedVariables['BASE_URL']
            BASIC_USERNAME = selectedVariables['BASIC_USERNAME']
            BASIC_PASSWORD = selectedVariables['BASIC_PASSWORD']
            PASSWORD = selectedVariables['PASSWORD']
            RANDOM_EMAIL_REGISTER = selectedVariables['RANDOM_EMAIL_REGISTER']
            
        } catch (Exception e) {
            TestCaseMain.logGlobalVariableError(e)
        }
    }
}
