package com.tencent.youtu.sdkkitframework.common;

import com.dynatrace.android.agent.Global;
import com.google.common.base.Ascii;
import com.google.common.net.HttpHeaders;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import com.tencent.youtu.sdkkitframework.framework.YtFSM;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Random;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class CommonUtils {
    public static final String ALGORITHM = "TC3-HMAC-SHA256";
    public static final String CT_JSON = "application/json;";
    public static final String HOST = "ocr.tencentcloudapi.com";
    public static final int MAX_TIMEOUT_MS = 30000;
    public static final int MIN_TIMEOUT_MS = 0;
    public static final String SERVICE = "ocr";
    public static final String TAG = "CommonUtils";
    public static final String UTF8 = "UTF-8";
    public static ConcurrentHashMap<String, BenchMarkTime> benchMarkMaps = new ConcurrentHashMap<>();
    public static final char[] hexCode = "0123456789ABCDEF".toCharArray();

    public static class BenchMarkTime {
        public long begin;
        public long total = 0;
        public long tick = 0;
        public long cur = 0;
        public long avg = 0;
        public long min = Long.MAX_VALUE;
        public long max = Long.MIN_VALUE;

        public void begin() {
            this.begin = System.currentTimeMillis();
        }

        public void end() {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.begin;
            this.cur = jCurrentTimeMillis;
            update(jCurrentTimeMillis);
        }

        public String getTime() {
            StringBuilder sb = new StringBuilder("avg: ");
            sb.append(this.avg);
            sb.append("ms min: ");
            sb.append(this.min);
            sb.append("ms max: ");
            sb.append(this.max);
            sb.append("ms cur: ");
            sb.append(this.cur);
            sb.append("ms");
            return sb.toString();
        }

        private void update(long j) {
            this.tick++;
            this.min = Math.min(j, this.min);
            this.max = Math.max(j, this.max);
            long j2 = this.total + j;
            this.total = j2;
            this.avg = j2 / this.tick;
        }
    }

    public static String Base64Encode(byte[] bArr) {
        return Base64.getEncoder().encodeToString(bArr);
    }

    public static byte[] HmacSha1(byte[] bArr, String str) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance("HmacSHA1");
        mac.init(new SecretKeySpec(str.getBytes(), "HmacSHA1"));
        return mac.doFinal(bArr);
    }

    public static void benchMarkBegin(String str) {
        if (!benchMarkMaps.containsKey(str)) {
            benchMarkMaps.put(str, new BenchMarkTime());
        }
        benchMarkMaps.get(str).begin();
    }

    public static long benchMarkEnd(String str) {
        if (!benchMarkMaps.containsKey(str)) {
            return 0L;
        }
        BenchMarkTime benchMarkTime = benchMarkMaps.get(str);
        benchMarkTime.end();
        StringBuilder sb = new StringBuilder("benchMarkEnd -- ");
        sb.append(str);
        sb.append(" : ");
        sb.append(benchMarkTime.cur);
        sb.append("ms");
        YtLogger.d(TAG, sb.toString());
        return benchMarkTime.cur;
    }

    public static String bytesToHexFun(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            sb.append(String.format("%02x", Integer.valueOf(b & 255)));
        }
        return sb.toString();
    }

    public static String encodeHexString(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b : bArr) {
            stringBuffer.append(byteToHex(b));
        }
        return stringBuffer.toString();
    }

    public static HashMap<String, String> getAuthorization(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        StringBuilder sb = new StringBuilder();
        sb.append(strValueOf);
        sb.append("000");
        String str8 = simpleDateFormat.format(new Date(Long.parseLong(sb.toString())));
        String strSha256Hex = sha256Hex(str);
        StringBuilder sb2 = new StringBuilder("POST\n/\n\ncontent-type:application/json\nhost:ocr.tencentcloudapi.com\n\ncontent-type;host\n");
        sb2.append(strSha256Hex);
        String string = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(str8);
        sb3.append("/ocr/tc3_request");
        String string2 = sb3.toString();
        String strSha256Hex2 = sha256Hex(string);
        StringBuilder sb4 = new StringBuilder("TC3-HMAC-SHA256\n");
        sb4.append(strValueOf);
        sb4.append(Global.NEWLINE);
        sb4.append(string2);
        sb4.append(Global.NEWLINE);
        sb4.append(strSha256Hex2);
        String string3 = sb4.toString();
        StringBuilder sb5 = new StringBuilder("TC3");
        sb5.append(str3);
        String strBytesToHexFun = bytesToHexFun(hmac256(hmac256(hmac256(hmac256(sb5.toString().getBytes("UTF-8"), str8), SERVICE), "tc3_request"), string3));
        StringBuilder sb6 = new StringBuilder("TC3-HMAC-SHA256 Credential=");
        sb6.append(str2);
        sb6.append("/");
        sb6.append(string2);
        sb6.append(", SignedHeaders=content-type;host, Signature=");
        sb6.append(strBytesToHexFun);
        String string4 = sb6.toString();
        HashMap<String, String> map = new HashMap<>();
        if (str4 != null && !str4.isEmpty()) {
            map.put("X-TC-Token", str4);
        }
        map.put(HttpHeaders.AUTHORIZATION, string4);
        map.put("Content-Type", CT_JSON);
        map.put(HttpHeaders.HOST, HOST);
        map.put("X-TC-Action", str5);
        map.put("X-TC-Timestamp", strValueOf);
        map.put("X-TC-Version", str6);
        map.put("X-TC-Region", str7);
        return map;
    }

    public static String getBenchMarkTime(String str) {
        if (!benchMarkMaps.containsKey(str)) {
            return "";
        }
        StringBuilder sb = new StringBuilder("[");
        sb.append(str);
        sb.append("]");
        sb.append(benchMarkMaps.get(str).getTime());
        return sb.toString();
    }

    public static byte[] getSignature(String str, String str2) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance("HmacSHA1");
        mac.init(new SecretKeySpec(str2.getBytes(), mac.getAlgorithm()));
        return mac.doFinal(str.getBytes());
    }

    public static String getYouTuAppSign(long j, String str, String str2, String str3) {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String str4 = String.format("a=%d&b=%s&k=%s&t=%d&e=%d&r=%d", Long.valueOf(j), str3, str, Long.valueOf(jCurrentTimeMillis), Long.valueOf(jCurrentTimeMillis + 2592000), Integer.valueOf(Math.abs(new Random().nextInt())));
        byte[] bArrHmacSha1 = HmacSha1(str4, str2);
        byte[] bArr = new byte[bArrHmacSha1.length + str4.getBytes().length];
        System.arraycopy(bArrHmacSha1, 0, bArr, 0, bArrHmacSha1.length);
        System.arraycopy(str4.getBytes(), 0, bArr, bArrHmacSha1.length, str4.getBytes().length);
        return Base64Encode(bArr);
    }

    public static String getYouTuAppSignTC3(String str, String str2, String str3, String str4) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        StringBuilder sb = new StringBuilder();
        sb.append(str4);
        sb.append("000");
        String str5 = simpleDateFormat.format(new Date(Long.valueOf(sb.toString()).longValue()));
        String strSha256Hex = sha256Hex(str3);
        StringBuilder sb2 = new StringBuilder("POST\n/\n\ncontent-type:application/json\nhost:ocr.tencentcloudapi.com\n\ncontent-type;host\n");
        sb2.append(strSha256Hex);
        String string = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(str5);
        sb3.append("/ocr/tc3_request");
        String string2 = sb3.toString();
        String strSha256Hex2 = sha256Hex(string);
        StringBuilder sb4 = new StringBuilder("TC3-HMAC-SHA256\n");
        sb4.append(str4);
        sb4.append(Global.NEWLINE);
        sb4.append(string2);
        sb4.append(Global.NEWLINE);
        sb4.append(strSha256Hex2);
        String string3 = sb4.toString();
        StringBuilder sb5 = new StringBuilder("TC3");
        sb5.append(str2);
        String lowerCase = bytesToHexFun(hmac256(hmac256(hmac256(hmac256(sb5.toString().getBytes("UTF-8"), str5), SERVICE), "tc3_request"), string3)).toLowerCase();
        StringBuilder sb6 = new StringBuilder("TC3-HMAC-SHA256 Credential=");
        sb6.append(str);
        sb6.append("/");
        sb6.append(string2);
        sb6.append(", SignedHeaders=content-type;host, Signature=");
        sb6.append(lowerCase);
        return sb6.toString();
    }

    public static String getYoutuOpenAppSign(String str, String str2, String str3, String str4) throws NoSuchAlgorithmException, InvalidKeyException {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        int iAbs = Math.abs(new Random().nextInt());
        StringBuilder sb = new StringBuilder("a=");
        sb.append(str);
        sb.append("&k=");
        sb.append(str2);
        sb.append("&e=");
        sb.append(2592000 + jCurrentTimeMillis);
        sb.append("&t=");
        sb.append(jCurrentTimeMillis);
        sb.append("&r=");
        sb.append(iAbs);
        sb.append("&u=");
        sb.append(str4);
        sb.append("&f=");
        String string = sb.toString();
        byte[] signature = getSignature(string, str3);
        byte[] bArr = new byte[signature.length + string.getBytes().length];
        System.arraycopy(signature, 0, bArr, 0, signature.length);
        System.arraycopy(string.getBytes(), 0, bArr, signature.length, string.getBytes().length);
        return new String(android.util.Base64.encode(bArr, 2));
    }

    public static byte[] hmac256(byte[] bArr, String str) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(bArr, mac.getAlgorithm()));
        return mac.doFinal(str.getBytes("UTF-8"));
    }

    public static String makeMessageJson(int i, String str, String str2) {
        try {
            new JSONObject(str2);
            return str2;
        } catch (Exception unused) {
            StringBuilder sb = new StringBuilder("{ \"errorcode\":");
            sb.append(i);
            sb.append(",\"errormsg\": \"");
            sb.append(str);
            sb.append("\",\"extrainfo\":\"");
            sb.append(str2);
            sb.append("\"}");
            return sb.toString();
        }
    }

    public static String printHexBinary(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            char[] cArr = hexCode;
            sb.append(cArr[(b >> 4) & 15]);
            sb.append(cArr[b & Ascii.SI]);
        }
        return sb.toString();
    }

    public static void reportException(String str, Exception exc) {
        YtSDKStats ytSDKStats = YtSDKStats.getInstance();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" cause exception: ");
        sb.append(exc.getLocalizedMessage());
        ytSDKStats.reportInfo(sb.toString());
        YtFSM.getInstance().sendFSMEvent(new HashMap<String, Object>(exc) { // from class: com.tencent.youtu.sdkkitframework.common.CommonUtils.1
            public final /* synthetic */ Exception val$e;

            {
                this.val$e = exc;
                put(StateEvent.Name.UI_ACTION, StateEvent.ActionValue.PROCESS_FIN);
                put(StateEvent.Name.UI_TIPS, StringCode.RST_FAILED);
                put(StateEvent.Name.PROCESS_RESULT, StateEvent.ProcessResult.FAILED);
                put(StateEvent.Name.ERROR_CODE, Integer.valueOf(ErrorCode.YT_SDK_PARAM_ERROR));
                put("message", CommonUtils.makeMessageJson(ErrorCode.YT_SDK_PARAM_ERROR, StringCode.RST_FAILED, exc.getLocalizedMessage()));
            }
        });
    }

    public static String sha256Hex(String str) {
        return printHexBinary(MessageDigest.getInstance("SHA-256").digest(str.getBytes("UTF-8"))).toLowerCase();
    }

    public static String byteToHex(byte b) {
        return new String(new char[]{Character.forDigit((b >> 4) & 15, 16), Character.forDigit(b & Ascii.SI, 16)});
    }

    public static byte[] HmacSha1(String str, String str2) {
        return HmacSha1(str.getBytes(), str2);
    }
}
