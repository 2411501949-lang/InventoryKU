package com.inventoryku.session;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {

    private SharedPreferences pref;
    private SharedPreferences.Editor editor;

    public SessionManager(Context context){

        pref = context.getSharedPreferences("LOGIN",Context.MODE_PRIVATE);
        editor = pref.edit();

    }

    public void setLogin(boolean login){

        editor.putBoolean("login",login);
        editor.apply();

    }

    public boolean isLogin(){

        return pref.getBoolean("login",false);

    }

    public void logout(){

        editor.clear();
        editor.apply();

    }

}