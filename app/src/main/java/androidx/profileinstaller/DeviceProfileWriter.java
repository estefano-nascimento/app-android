package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import androidx.profileinstaller.ProfileInstaller;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public class DeviceProfileWriter {
    private byte[] ArtificialStackFrames;
    DexProfileData[] ColorUtils;
    final byte[] ColorUtilsCompanion;
    boolean FlutterError = false;
    final AssetManager IsEnabledMessage;
    final ProfileInstaller.DiagnosticsCallback IsEnabledMessageCompanion;
    private final File Messages_gKt;
    private final String ToggleMessage;
    private final Executor ToggleMessageCompanion;
    private final String WakelockPlusApi;
    private final String WakelockPlusApiCompanion;

    public DeviceProfileWriter(AssetManager assetManager, Executor executor, ProfileInstaller.DiagnosticsCallback diagnosticsCallback, String str, String str2, String str3, File file) {
        this.IsEnabledMessage = assetManager;
        this.ToggleMessageCompanion = executor;
        this.IsEnabledMessageCompanion = diagnosticsCallback;
        this.WakelockPlusApi = str;
        this.WakelockPlusApiCompanion = str2;
        this.ToggleMessage = str3;
        this.Messages_gKt = file;
        byte[] bArr = null;
        if (Build.VERSION.SDK_INT >= 24 && Build.VERSION.SDK_INT <= 34) {
            switch (Build.VERSION.SDK_INT) {
                case 24:
                case 25:
                    bArr = ProfileVersion.ColorUtils;
                    break;
                case 26:
                    bArr = ProfileVersion.IsEnabledMessage;
                    break;
                case 27:
                    bArr = ProfileVersion.IsEnabledMessageCompanion;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = ProfileVersion.WakelockPlusApi;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = ProfileVersion.WakelockPlusApiCompanion;
                    break;
            }
        }
        this.ColorUtilsCompanion = bArr;
    }

    public final boolean IsEnabledMessageCompanion() {
        if (this.ColorUtilsCompanion == null) {
            this.ToggleMessageCompanion.execute(new DeviceProfileWriter$$ExternalSyntheticLambda0(this, 3, Integer.valueOf(Build.VERSION.SDK_INT)));
            return false;
        }
        Object obj = null;
        int i = 4;
        if (this.Messages_gKt.exists()) {
            if (!this.Messages_gKt.canWrite()) {
                this.ToggleMessageCompanion.execute(new DeviceProfileWriter$$ExternalSyntheticLambda0(this, i, obj));
                return false;
            }
        } else {
            try {
                this.Messages_gKt.createNewFile();
            } catch (IOException unused) {
                this.ToggleMessageCompanion.execute(new DeviceProfileWriter$$ExternalSyntheticLambda0(this, i, obj));
                return false;
            }
        }
        this.FlutterError = true;
        return true;
    }

    private InputStream IsEnabledMessage(AssetManager assetManager, String str) throws IOException {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message != null && message.contains("compressed")) {
                this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(5, null);
            }
            return null;
        }
    }

    final InputStream ColorUtilsCompanion(AssetManager assetManager) {
        try {
            return IsEnabledMessage(assetManager, this.WakelockPlusApiCompanion);
        } catch (FileNotFoundException e) {
            this.IsEnabledMessageCompanion.FlutterError(6, e);
            return null;
        } catch (IOException e2) {
            this.IsEnabledMessageCompanion.FlutterError(7, e2);
            return null;
        }
    }

    final DexProfileData[] IsEnabledMessageCompanion(InputStream inputStream) {
        try {
            try {
                DexProfileData[] dexProfileDataArrColorUtils = ProfileTranscoder.ColorUtils(inputStream, ProfileTranscoder.FlutterError(inputStream, ProfileTranscoder.FlutterError), this.WakelockPlusApi);
                try {
                    inputStream.close();
                    return dexProfileDataArrColorUtils;
                } catch (IOException e) {
                    this.IsEnabledMessageCompanion.FlutterError(7, e);
                    return dexProfileDataArrColorUtils;
                }
            } catch (IOException e2) {
                this.IsEnabledMessageCompanion.FlutterError(7, e2);
                return null;
            } catch (IllegalStateException e3) {
                this.IsEnabledMessageCompanion.FlutterError(8, e3);
                return null;
            }
        } finally {
            try {
                inputStream.close();
            } catch (IOException e4) {
                this.IsEnabledMessageCompanion.FlutterError(7, e4);
            }
        }
    }

    final DeviceProfileWriter FlutterError(DexProfileData[] dexProfileDataArr, byte[] bArr) {
        InputStream inputStreamIsEnabledMessage;
        try {
            inputStreamIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessage, this.ToggleMessage);
        } catch (FileNotFoundException e) {
            this.IsEnabledMessageCompanion.FlutterError(9, e);
        } catch (IOException e2) {
            this.IsEnabledMessageCompanion.FlutterError(7, e2);
        } catch (IllegalStateException e3) {
            this.ColorUtils = null;
            this.IsEnabledMessageCompanion.FlutterError(8, e3);
        }
        if (inputStreamIsEnabledMessage == null) {
            if (inputStreamIsEnabledMessage != null) {
                inputStreamIsEnabledMessage.close();
            }
            return null;
        }
        try {
            this.ColorUtils = ProfileTranscoder.ColorUtils(inputStreamIsEnabledMessage, ProfileTranscoder.FlutterError(inputStreamIsEnabledMessage, ProfileTranscoder.ColorUtils), bArr, dexProfileDataArr);
            if (inputStreamIsEnabledMessage != null) {
                inputStreamIsEnabledMessage.close();
            }
            return this;
        } catch (Throwable th) {
            if (inputStreamIsEnabledMessage != null) {
                try {
                    inputStreamIsEnabledMessage.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final DeviceProfileWriter ColorUtils() {
        ByteArrayOutputStream byteArrayOutputStream;
        DexProfileData[] dexProfileDataArr = this.ColorUtils;
        byte[] bArr = this.ColorUtilsCompanion;
        if (dexProfileDataArr != null && bArr != null) {
            if (this.FlutterError) {
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                } catch (IOException e) {
                    this.IsEnabledMessageCompanion.FlutterError(7, e);
                } catch (IllegalStateException e2) {
                    this.IsEnabledMessageCompanion.FlutterError(8, e2);
                }
                try {
                    ProfileTranscoder.ColorUtils(byteArrayOutputStream, bArr);
                    if (!ProfileTranscoder.FlutterError(byteArrayOutputStream, bArr, dexProfileDataArr)) {
                        this.IsEnabledMessageCompanion.FlutterError(5, null);
                        this.ColorUtils = null;
                        byteArrayOutputStream.close();
                        return this;
                    }
                    this.ArtificialStackFrames = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    this.ColorUtils = null;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } else {
                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
            }
        }
        return this;
    }

    public final boolean ColorUtilsCompanion() {
        byte[] bArr = this.ArtificialStackFrames;
        if (bArr == null) {
            return false;
        }
        if (this.FlutterError) {
            byte[] bArr2 = null;
            byte b = 0;
            byte b2 = 0;
            byte b3 = 0;
            byte b4 = 0;
            try {
                try {
                    try {
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(this.Messages_gKt);
                            try {
                                Encoding.ColorUtilsCompanion(byteArrayInputStream, fileOutputStream);
                                this.ToggleMessageCompanion.execute(new DeviceProfileWriter$$ExternalSyntheticLambda0(this, 1, b == true ? 1 : 0));
                                fileOutputStream.close();
                                byteArrayInputStream.close();
                                return true;
                            } finally {
                            }
                        } catch (Throwable th) {
                            try {
                                byteArrayInputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (FileNotFoundException e) {
                        this.ToggleMessageCompanion.execute(new DeviceProfileWriter$$ExternalSyntheticLambda0(this, 6, e));
                        return false;
                    }
                } catch (IOException e2) {
                    this.ToggleMessageCompanion.execute(new DeviceProfileWriter$$ExternalSyntheticLambda0(this, 7, e2));
                    return false;
                }
            } finally {
                this.ArtificialStackFrames = null;
                this.ColorUtils = null;
            }
        }
        throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
    }
}
