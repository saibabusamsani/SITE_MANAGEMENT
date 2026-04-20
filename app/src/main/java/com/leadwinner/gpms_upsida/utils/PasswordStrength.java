package com.leadwinner.gpms_upsida.utils;

import android.graphics.Color;
import android.view.View;

public enum PasswordStrength
{

    WEAK(0, Color.RED), MEDIUM(1, Color.argb(255, 220, 185, 0)), VERY_STRONG(3,  Color.rgb(42, 145, 54));

    //--------REQUIREMENTS--------
    static int REQUIRED_LENGTH = 8;
    static int MAXIMUM_LENGTH = 8;
    static boolean REQUIRE_SPECIAL_CHARACTERS = true;
    static boolean REQUIRE_DIGITS = false;
    static boolean REQUIRE_LOWER_CASE = true;
    static boolean REQUIRE_UPPER_CASE = true;

    int resId;
    int color;

    PasswordStrength(int resId, int color)
    {
        this.resId = resId;
        this.color = color;
    }

    public int getValue()
    {
        return resId;
    }

    public int getColor()
    {
        return color;
    }

    public static PasswordStrength calculateStrength(String password, View view)
    {
        int currentScore = 0;
        boolean sawUpper = false;
        boolean sawLower = false;
        boolean sawDigit = false;
        boolean sawSpecial = false;

        for (int i = 0; i < password.length(); i++)
        {
            char c = password.charAt(i);

            if (!sawSpecial && !Character.isLetterOrDigit(c))
            {
                currentScore += 1;
                sawSpecial = true;
            }
            else
            {
                if (!sawDigit && Character.isDigit(c))
                {
                    currentScore += 1;
                    sawDigit = true;
                }
                else
                {
                    if (!sawUpper || !sawLower)
                    {
                        if (Character.isUpperCase(c))
                            sawUpper = true;
                        else
                            sawLower = true;
                        if (sawUpper || sawLower)
                            currentScore += 1;
                    }
                }
            }
        }

        if (password.length() >= REQUIRED_LENGTH)
        {
            if ((REQUIRE_SPECIAL_CHARACTERS && sawSpecial)
                    && (REQUIRE_UPPER_CASE && sawUpper)
                    /* || (REQUIRE_LOWER_CASE && !sawLower)
                   || (REQUIRE_DIGITS && !sawDigit)*/)
            {
                currentScore = 1;
                if (password.length() >MAXIMUM_LENGTH)
                {
                    currentScore = 2;
                }
            }
            else
            {
                currentScore = 0;

            }
        }
        else
        {
            currentScore = 0;
        }

        switch (currentScore)
        {
            case 0:
                view.setBackgroundColor(WEAK.getColor());
                return WEAK;
            case 1:

                view.setBackgroundColor(MEDIUM.getColor());
                return MEDIUM;
            case 2:
                view.setBackgroundColor(VERY_STRONG.getColor());
                return VERY_STRONG;

            default:

        }

        return VERY_STRONG;
    }

}