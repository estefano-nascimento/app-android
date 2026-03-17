package com.auth0.android.provider;

import android.text.TextUtils;
import com.auth0.android.request.internal.Jwt;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
class IdTokenVerifier {
    private static final Integer IsEnabledMessageCompanion = 60;

    IdTokenVerifier() {
    }

    static void ColorUtilsCompanion(Jwt jwt, IdTokenVerificationOptions idTokenVerificationOptions) throws TokenValidationException {
        Date time;
        Integer num;
        idTokenVerificationOptions.ToggleMessageCompanion.IsEnabledMessageCompanion(jwt);
        if (TextUtils.isEmpty(jwt.ToggleMessageCompanion)) {
            throw new TokenValidationException("Issuer (iss) claim must be a string present in the ID token");
        }
        if (!jwt.ToggleMessageCompanion.equals(idTokenVerificationOptions.IsEnabledMessage)) {
            throw new TokenValidationException(String.format("Issuer (iss) claim mismatch in the ID token, expected \"%s\", found \"%s\"", idTokenVerificationOptions.IsEnabledMessage, jwt.ToggleMessageCompanion));
        }
        if (TextUtils.isEmpty(jwt.ArtificialStackFrames)) {
            throw new TokenValidationException("Subject (sub) claim must be a string present in the ID token");
        }
        List<String> list = jwt.IsEnabledMessage;
        if (list == null || list.isEmpty()) {
            throw new TokenValidationException("Audience (aud) claim must be a string or array of strings present in the ID token");
        }
        if (!list.contains(idTokenVerificationOptions.ColorUtils)) {
            throw new TokenValidationException(String.format("Audience (aud) claim mismatch in the ID token; expected \"%s\" but was not one of \"%s\"", idTokenVerificationOptions.ColorUtils, jwt.IsEnabledMessage));
        }
        Calendar calendar = Calendar.getInstance();
        if (idTokenVerificationOptions.ColorUtilsCompanion == null) {
            time = calendar.getTime();
        } else {
            time = idTokenVerificationOptions.ColorUtilsCompanion;
        }
        if (idTokenVerificationOptions.IsEnabledMessageCompanion == null) {
            num = IsEnabledMessageCompanion;
        } else {
            num = idTokenVerificationOptions.IsEnabledMessageCompanion;
        }
        int iIntValue = num.intValue();
        if (jwt.Messages_gKt == null) {
            throw new TokenValidationException("Expiration Time (exp) claim must be a number present in the ID token");
        }
        calendar.setTime(jwt.Messages_gKt);
        calendar.add(13, iIntValue);
        Date time2 = calendar.getTime();
        if (time.after(time2)) {
            throw new TokenValidationException(String.format("Expiration Time (exp) claim error in the ID token; current time (%d) is after expiration time (%d)", Long.valueOf(time.getTime() / 1000), Long.valueOf(time2.getTime() / 1000)));
        }
        if (jwt.WakelockPlusApi == null) {
            throw new TokenValidationException("Issued At (iat) claim must be a number present in the ID token");
        }
        if (idTokenVerificationOptions.Messages_gKt != null) {
            String str = jwt.WakelockPlusApiCodec;
            if (TextUtils.isEmpty(str)) {
                throw new TokenValidationException("Nonce (nonce) claim must be a string present in the ID token");
            }
            if (!idTokenVerificationOptions.Messages_gKt.equals(str)) {
                throw new TokenValidationException(String.format("Nonce (nonce) claim mismatch in the ID token; expected \"%s\", found \"%s\"", idTokenVerificationOptions.Messages_gKt, str));
            }
        }
        if (idTokenVerificationOptions.WakelockPlusApiCompanion != null) {
            String str2 = jwt.WakelockPlusApiCompanioncodec2;
            if (TextUtils.isEmpty(str2)) {
                throw new TokenValidationException("Organization Id (org_id) claim must be a string present in the ID token");
            }
            if (!idTokenVerificationOptions.WakelockPlusApiCompanion.equals(str2)) {
                throw new TokenValidationException(String.format("Organization Id (org_id) claim mismatch in the ID token; expected \"%s\", found \"%s\"", idTokenVerificationOptions.WakelockPlusApiCompanion, str2));
            }
        }
        if (list.size() > 1) {
            String str3 = jwt.ColorUtilsCompanion;
            if (TextUtils.isEmpty(str3)) {
                throw new TokenValidationException("Authorized Party (azp) claim must be a string present in the ID token when Audience (aud) claim has multiple values");
            }
            if (!idTokenVerificationOptions.ColorUtils.equals(str3)) {
                throw new TokenValidationException(String.format("Authorized Party (azp) claim mismatch in the ID token; expected \"%s\", found \"%s\"", idTokenVerificationOptions.ColorUtils, str3));
            }
        }
        if (idTokenVerificationOptions.FlutterError != null) {
            Date date = jwt.FlutterError;
            if (date == null) {
                throw new TokenValidationException("Authentication Time (auth_time) claim must be a number present in the ID token when Max Age (max_age) is specified");
            }
            calendar.setTime(date);
            calendar.add(13, idTokenVerificationOptions.FlutterError.intValue());
            calendar.add(13, iIntValue);
            Date time3 = calendar.getTime();
            if (time.after(time3)) {
                throw new TokenValidationException(String.format("Authentication Time (auth_time) claim in the ID token indicates that too much time has passed since the last end-user authentication. Current time (%d) is after last auth at (%d)", Long.valueOf(time.getTime() / 1000), Long.valueOf(time3.getTime() / 1000)));
            }
        }
    }
}
