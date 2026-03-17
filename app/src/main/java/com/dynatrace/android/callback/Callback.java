package com.dynatrace.android.callback;

import android.app.Application;
import android.view.MenuItem;
import android.view.View;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.conf.ConfigurationFactory;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.callback.CallbackCore;
import com.dynatrace.android.callback.CbConstants;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URLConnection;

/* JADX INFO: loaded from: classes.dex */
public final class Callback {
    private static final String LOGTAG = Global.LOG_PREFIX + "Callback";
    public static boolean useRequestHeaders = false;
    public static boolean useResponseHeaders = false;

    private Callback() {
    }

    public static void onCreate(Application application) {
        CallbackCore.init(application, ConfigurationFactory.getConfiguration());
    }

    public static void newInstance(HttpURLConnection httpURLConnection) {
        if (Global.isAlive.get()) {
            CallbackCore.addConnection(httpURLConnection, false);
        }
    }

    public static void openConnection(URLConnection uRLConnection) {
        if (Global.isAlive.get() && (uRLConnection instanceof HttpURLConnection)) {
            CallbackCore.addConnection((HttpURLConnection) uRLConnection, true);
        }
    }

    public static InputStream getInputStream(URLConnection uRLConnection) throws Exception {
        if (uRLConnection instanceof HttpURLConnection) {
            return getInputStream((HttpURLConnection) uRLConnection);
        }
        return uRLConnection.getInputStream();
    }

    public static InputStream getInputStream(HttpURLConnection httpURLConnection) throws Exception {
        if (!Global.isAlive.get()) {
            return httpURLConnection.getInputStream();
        }
        ConnStateParms connStateParms = new ConnStateParms(httpURLConnection, CbConstants.WrMethod.getInputStream, CbConstants.WrStates.PRE_EXEC, 0, useResponseHeaders, useRequestHeaders);
        try {
            try {
                updateConnection(connStateParms);
                InputStream inputStream = httpURLConnection.getInputStream();
                getRespCodeFromConn(httpURLConnection, connStateParms);
                connStateParms.state = CbConstants.WrStates.POST_EXEC_OK;
                updateConnection(connStateParms);
                return inputStream;
            } catch (Exception e) {
                connStateParms.reason = e.toString();
                connStateParms.exception = e;
                throw e;
            }
        } finally {
            getRespCodeFromConn(httpURLConnection, connStateParms);
            connStateParms.state = CbConstants.WrStates.POST_EXEC_ERR;
            updateConnection(connStateParms);
        }
    }

    public static OutputStream getOutputStream(URLConnection uRLConnection) throws Exception {
        if (uRLConnection instanceof HttpURLConnection) {
            return getOutputStream((HttpURLConnection) uRLConnection);
        }
        return uRLConnection.getOutputStream();
    }

    public static OutputStream getOutputStream(HttpURLConnection httpURLConnection) throws Exception {
        if (!Global.isAlive.get()) {
            return httpURLConnection.getOutputStream();
        }
        ConnStateParms connStateParms = new ConnStateParms(httpURLConnection, CbConstants.WrMethod.getOutputStream, CbConstants.WrStates.PRE_EXEC, 0, useResponseHeaders, useRequestHeaders);
        try {
            try {
                updateConnection(connStateParms);
                OutputStream outputStream = httpURLConnection.getOutputStream();
                connStateParms.state = CbConstants.WrStates.POST_EXEC_OK;
                updateConnection(connStateParms);
                return outputStream;
            } catch (Exception e) {
                connStateParms.reason = e.toString();
                connStateParms.exception = e;
                throw e;
            }
        } finally {
            connStateParms.state = CbConstants.WrStates.POST_EXEC_ERR;
            updateConnection(connStateParms);
        }
    }

    public static int getResponseCode(HttpURLConnection httpURLConnection) throws Exception {
        if (!Global.isAlive.get()) {
            return httpURLConnection.getResponseCode();
        }
        ConnStateParms connStateParms = new ConnStateParms(httpURLConnection, CbConstants.WrMethod.getResponseCode, CbConstants.WrStates.PRE_EXEC, 0, useResponseHeaders, useRequestHeaders);
        int responseCode = -1;
        try {
            try {
                updateConnection(connStateParms);
                responseCode = httpURLConnection.getResponseCode();
                getRespCodeFromConn(httpURLConnection, connStateParms);
                connStateParms.state = CbConstants.WrStates.POST_EXEC_OK;
                updateConnection(connStateParms);
                return responseCode;
            } catch (Exception e) {
                connStateParms.reason = e.toString();
                connStateParms.exception = e;
                throw e;
            }
        } finally {
            connStateParms.respCode = responseCode;
            connStateParms.state = CbConstants.WrStates.POST_EXEC_ERR;
            updateConnection(connStateParms);
        }
    }

    private static int getRespCodeFromConn(HttpURLConnection httpURLConnection, ConnStateParms connStateParms) {
        int responseCode;
        try {
            responseCode = httpURLConnection.getResponseCode();
            try {
                connStateParms.reason = httpURLConnection.getResponseMessage();
            } catch (Exception e) {
                e = e;
                if (connStateParms.reason == null) {
                    connStateParms.reason = e.getMessage();
                }
            }
        } catch (Exception e2) {
            e = e2;
            responseCode = -1;
        }
        connStateParms.respCode = responseCode;
        return responseCode;
    }

    private static void updateConnection(ConnStateParms connStateParms) {
        try {
            CallbackCore.updateConnection(connStateParms);
        } catch (Exception e) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, connStateParms.toString(), e);
            }
        }
    }

    public static void onClick_enter(View view) {
        if (Global.isAlive.get()) {
            CallbackCore.onUserActionEnter(CallbackCore.ListenerActionType.Clicked, view);
        }
    }

    public static void onClick_exit() {
        CallbackCore.onUserActionExit(CallbackCore.ListenerActionType.Clicked);
    }

    public static void onItemClick_enter(View view, int i) {
        if (Global.isAlive.get()) {
            CallbackCore.onUserActionEnter(CallbackCore.ListenerActionType.ItemClicked, view);
        }
    }

    public static void onItemClick_exit() {
        CallbackCore.onUserActionExit(CallbackCore.ListenerActionType.ItemClicked);
    }

    public static void onPageSelected_enter(int i) {
        if (Global.isAlive.get()) {
            CallbackCore.onUserActionEnter(CallbackCore.ListenerActionType.PageSelected);
        }
    }

    public static void onPageSelected_exit() {
        CallbackCore.onUserActionExit(CallbackCore.ListenerActionType.PageSelected);
    }

    public static void onItemSelected_enter(View view, int i) {
        if (Global.isAlive.get()) {
            CallbackCore.onUserActionEnter(CallbackCore.ListenerActionType.ItemSelected, view);
        }
    }

    public static void onItemSelected_exit() {
        CallbackCore.onUserActionExit(CallbackCore.ListenerActionType.ItemSelected);
    }

    public static void onMenuItemClick_enter(MenuItem menuItem) {
        if (Global.isAlive.get()) {
            CallbackCore.onUserActionEnter(CallbackCore.ListenerActionType.MenuItemClick, menuItem);
        }
    }

    public static void onMenuItemClick_exit() {
        CallbackCore.onUserActionExit(CallbackCore.ListenerActionType.MenuItemClick);
    }

    public static void onOptionsItemSelected_enter(MenuItem menuItem) {
        if (Global.isAlive.get()) {
            CallbackCore.onUserActionEnter(CallbackCore.ListenerActionType.OptionsItemSelected, menuItem);
        }
    }

    public static void onOptionsItemSelected_exit() {
        CallbackCore.onUserActionExit(CallbackCore.ListenerActionType.OptionsItemSelected);
    }

    public static void onRefresh_enter() {
        if (Global.isAlive.get()) {
            CallbackCore.onUserActionEnter(CallbackCore.ListenerActionType.SwipeToRefresh, CallbackCore.ListenerActionType.SwipeToRefresh.toString());
        }
    }

    public static void onRefresh_exit() {
        CallbackCore.onUserActionExit(CallbackCore.ListenerActionType.SwipeToRefresh);
    }
}
