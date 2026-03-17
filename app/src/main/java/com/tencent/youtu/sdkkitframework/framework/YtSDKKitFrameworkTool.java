package com.tencent.youtu.sdkkitframework.framework;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.dynatrace.android.agent.Global;
import com.google.common.base.Ascii;
import com.tencent.youtu.sdkkitframework.common.YTImageData;
import com.tencent.youtu.sdkkitframework.common.YtLogger;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes10.dex */
public class YtSDKKitFrameworkTool {
    public static char[] hexDigits = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static String huiYanVersion = "";
    public final String MD5_FILE_NAME = "files_md5";
    public final Map<String, String> moduleFileMd5Map = new ConcurrentHashMap();
    public final String TAG = "YtSDKKitFrameworkTool";

    public enum ModelValidityCode {
        VALIDITY_OK,
        NOT_FOUND_MODEL_DIR,
        NOT_FOUND_MODEL_MD5,
        READ_MD5_ERROR,
        VALIDITY_ERROR,
        TARGET_MD5_NOT_FOUND,
        CREATE_MD5_ERROR,
        MODEL_FILE_MISS
    }

    private String bytesToHexString(byte[] bArr) {
        if (bArr == null || bArr.length != 16) {
            return "";
        }
        char[] cArr = new char[32];
        int i = 0;
        int i2 = 0;
        while (i2 < 16) {
            byte b = bArr[i2];
            char[] cArr2 = hexDigits;
            cArr[i] = cArr2[(b >>> 4) & 15];
            cArr[i + 1] = cArr2[b & Ascii.SI];
            i2++;
            i += 2;
        }
        return new String(cArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.io.BufferedInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.tencent.youtu.sdkkitframework.framework.YtSDKKitFrameworkTool] */
    private String getFileMD5(File file) throws Throwable {
        ?? bufferedInputStream;
        String inputStreamMd5 = "";
        if (file != null && file.exists() && file.length() > 0) {
            ?? r2 = 0;
            r2 = 0;
            r2 = 0;
            r2 = 0;
            try {
                try {
                    try {
                        bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                        try {
                            inputStreamMd5 = getInputStreamMd5(bufferedInputStream);
                            bufferedInputStream.close();
                        } catch (FileNotFoundException e) {
                            e = e;
                            r2 = bufferedInputStream;
                            e.printStackTrace();
                            YtLogger.e(this.TAG, "get file  md5 error ", e);
                            if (r2 != 0) {
                                r2.close();
                                r2 = r2;
                            }
                            return inputStreamMd5;
                        } catch (OutOfMemoryError e2) {
                            e = e2;
                            r2 = bufferedInputStream;
                            YtLogger.e(this.TAG, "get file  md5 error oom", e);
                            if (r2 != 0) {
                                r2.close();
                                r2 = r2;
                            }
                            return inputStreamMd5;
                        } catch (Throwable th) {
                            th = th;
                            if (bufferedInputStream != 0) {
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e3) {
                                    YtLogger.e(this.TAG, "get file  md5 close io error:", e3);
                                }
                            }
                            throw th;
                        }
                    } catch (FileNotFoundException e4) {
                        e = e4;
                    } catch (OutOfMemoryError e5) {
                        e = e5;
                    }
                } catch (IOException e6) {
                    r2 = this.TAG;
                    YtLogger.e(r2, "get file  md5 close io error:", e6);
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream = r2;
            }
        }
        return inputStreamMd5;
    }

    public static native String getFrameworkVersion();

    private String getInputStreamMd5(InputStream inputStream) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bArr = new byte[4196];
            int i = 0;
            while (true) {
                int i2 = inputStream.read(bArr, 0, 4196);
                if (i2 == -1) {
                    break;
                }
                if (i2 > 0) {
                    messageDigest.update(bArr, 0, i2);
                    i += i2;
                }
            }
            return i == 0 ? "" : bytesToHexString(messageDigest.digest());
        } catch (IOException e) {
            e.printStackTrace();
            YtLogger.e(this.TAG, "get input stream  md5 error ", e);
            return "";
        } catch (NoSuchAlgorithmException e2) {
            e2.printStackTrace();
            YtLogger.e(this.TAG, "get input stream  md5 error ", e2);
            return "";
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0066, code lost:
    
        r10.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0069, code lost:
    
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006c, code lost:
    
        return -3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006e, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006f, code lost:
    
        com.tencent.youtu.sdkkitframework.common.YtLogger.e(r9.TAG, "get modle md5 to map close io  error:", r10);
        r10.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0077, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0078, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0079, code lost:
    
        com.tencent.youtu.sdkkitframework.common.YtLogger.e(r9.TAG, "get modle md5 to map close io error:", r10);
        r10.printStackTrace();
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0081, code lost:
    
        return -1;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int getModleMd5ToMap(java.io.File r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.youtu.sdkkitframework.framework.YtSDKKitFrameworkTool.getModleMd5ToMap(java.io.File):int");
    }

    public static void openBuglyShared(Context context) {
        synchronized (YtSDKKitFrameworkTool.class) {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences("BuglySdkInfos", 0).edit();
            String frameworkVersion = getFrameworkVersion();
            if (!TextUtils.isEmpty(huiYanVersion)) {
                StringBuilder sb = new StringBuilder();
                sb.append(frameworkVersion);
                sb.append(Global.UNDERSCORE);
                sb.append(huiYanVersion);
                frameworkVersion = sb.toString();
            }
            editorEdit.putString("63a0c81546", frameworkVersion);
            editorEdit.commit();
        }
    }

    public static native YTImageData rotateYUVImage(byte[] bArr, int i, int i2, int i3);

    private void searchFiles(File file, List<String> list) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            YtLogger.e(this.TAG, "dir is empty", null);
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                searchFiles(file2, list);
            } else {
                String path = file2.getPath();
                if (!file2.getName().equalsIgnoreCase("files_md5")) {
                    list.add(path);
                }
            }
        }
    }

    private int traverseFolder(File file) throws Throwable {
        CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList();
        searchFiles(file, copyOnWriteArrayList);
        if (copyOnWriteArrayList.size() == 0) {
            YtLogger.e(this.TAG, "dir is empty", null);
            return -1;
        }
        String name = file.getName();
        for (String str : copyOnWriteArrayList) {
            String strSubstring = str.substring(str.indexOf(name) + name.length() + 1);
            if (!this.moduleFileMd5Map.containsKey(strSubstring)) {
                String str2 = this.TAG;
                StringBuilder sb = new StringBuilder("the file name not found md5 with md5 map：");
                sb.append(strSubstring);
                YtLogger.e(str2, sb.toString(), null);
                return -3;
            }
            String fileMD5 = getFileMD5(new File(str));
            if (TextUtils.isEmpty(fileMD5)) {
                YtLogger.e(this.TAG, "create md5 by file is error,md5 is null", null);
                return -4;
            }
            if (!fileMD5.equalsIgnoreCase(this.moduleFileMd5Map.get(strSubstring))) {
                String str3 = this.TAG;
                StringBuilder sb2 = new StringBuilder("md5 validity by dir error,file name is ");
                sb2.append(strSubstring);
                sb2.append("   target md5 is ");
                sb2.append(this.moduleFileMd5Map.get(strSubstring));
                sb2.append(" cur md5 is ");
                sb2.append(fileMD5);
                YtLogger.e(str3, sb2.toString(), null);
                return -2;
            }
            this.moduleFileMd5Map.remove(strSubstring);
        }
        if (this.moduleFileMd5Map.size() == 0) {
            return 0;
        }
        for (String str4 : this.moduleFileMd5Map.keySet()) {
            String str5 = this.TAG;
            StringBuilder sb3 = new StringBuilder("module file miss:");
            sb3.append(str4);
            sb3.append(" md5:");
            sb3.append(this.moduleFileMd5Map.get(str4));
            YtLogger.e(str5, sb3.toString(), null);
        }
        return -5;
    }

    public static native YTImageData yuv2bgrImge(byte[] bArr, int i, int i2, int i3);

    public static native YTImageData yuvRotateAnd2bgrImge(byte[] bArr, int i, int i2, int i3, int i4);

    public ModelValidityCode md5ValidityByDir(String str) throws Throwable {
        String str2 = this.TAG;
        StringBuilder sb = new StringBuilder("module path :");
        sb.append(str);
        YtLogger.i(str2, sb.toString());
        File file = new File(str);
        if (!file.exists()) {
            String str3 = this.TAG;
            ModelValidityCode modelValidityCode = ModelValidityCode.NOT_FOUND_MODEL_DIR;
            YtLogger.e(str3, "md5 validity by dir error:NOT_FOUND_MODEL_DIR", null);
            return ModelValidityCode.NOT_FOUND_MODEL_DIR;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("files_md5");
        File file2 = new File(sb2.toString());
        if (!file2.exists()) {
            String str4 = this.TAG;
            ModelValidityCode modelValidityCode2 = ModelValidityCode.NOT_FOUND_MODEL_MD5;
            YtLogger.e(str4, "md5 validity by dir error:NOT_FOUND_MODEL_MD5", null);
            return ModelValidityCode.NOT_FOUND_MODEL_MD5;
        }
        if (getModleMd5ToMap(file2) != 0) {
            String str5 = this.TAG;
            ModelValidityCode modelValidityCode3 = ModelValidityCode.READ_MD5_ERROR;
            YtLogger.e(str5, "md5 validity by dir error:READ_MD5_ERROR", null);
            return ModelValidityCode.READ_MD5_ERROR;
        }
        int iTraverseFolder = traverseFolder(file);
        if (iTraverseFolder == -1) {
            String str6 = this.TAG;
            ModelValidityCode modelValidityCode4 = ModelValidityCode.NOT_FOUND_MODEL_DIR;
            YtLogger.e(str6, "md5 validity by dir error:NOT_FOUND_MODEL_DIR", null);
            return ModelValidityCode.NOT_FOUND_MODEL_DIR;
        }
        if (iTraverseFolder == -2) {
            String str7 = this.TAG;
            ModelValidityCode modelValidityCode5 = ModelValidityCode.VALIDITY_ERROR;
            YtLogger.e(str7, "md5 validity by dir error:VALIDITY_ERROR", null);
            return ModelValidityCode.VALIDITY_ERROR;
        }
        if (iTraverseFolder == -3) {
            String str8 = this.TAG;
            ModelValidityCode modelValidityCode6 = ModelValidityCode.TARGET_MD5_NOT_FOUND;
            YtLogger.e(str8, "md5 validity by dir error:TARGET_MD5_NOT_FOUND", null);
            return ModelValidityCode.TARGET_MD5_NOT_FOUND;
        }
        if (iTraverseFolder == -4) {
            String str9 = this.TAG;
            ModelValidityCode modelValidityCode7 = ModelValidityCode.CREATE_MD5_ERROR;
            YtLogger.e(str9, "md5 validity by dir error:CREATE_MD5_ERROR", null);
            return ModelValidityCode.CREATE_MD5_ERROR;
        }
        if (iTraverseFolder != -5) {
            YtLogger.d(this.TAG, "md5 validity by dir ok");
            return ModelValidityCode.VALIDITY_OK;
        }
        String str10 = this.TAG;
        ModelValidityCode modelValidityCode8 = ModelValidityCode.MODEL_FILE_MISS;
        YtLogger.e(str10, "md5 validity by dir error:MODEL_FILE_MISS", null);
        return ModelValidityCode.MODEL_FILE_MISS;
    }

    public static void setHuiYanVersion(String str) {
        huiYanVersion = str;
    }
}
