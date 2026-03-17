package com.mr.flutter.plugin.filepicker;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import androidx.core.app.ActivityCompat;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes10.dex */
public class FilePickerDelegate implements PluginRegistry.ActivityResultListener, PluginRegistry.RequestPermissionsResultListener {
    static final int ColorUtilsCompanion = (FilePickerPlugin.class.hashCode() + 43) & 65535;
    boolean ColorUtils;
    boolean FlutterError;
    EventChannel.EventSink IsEnabledMessage;
    String[] IsEnabledMessageCompanion;
    private final Activity Messages_gKt;
    MethodChannel.Result ToggleMessage;
    final PermissionManager ToggleMessageCompanion;
    String WakelockPlusApiCompanion;

    interface PermissionManager {
        boolean ColorUtilsCompanion(String str);

        void IsEnabledMessage(String str, int i);
    }

    static /* synthetic */ ArrayList ColorUtils(Bundle bundle) {
        if (Build.VERSION.SDK_INT < 33) {
            return bundle.getParcelableArrayList("selectedItems");
        }
        return bundle.getParcelableArrayList("selectedItems", Parcelable.class);
    }

    static /* synthetic */ void IsEnabledMessageCompanion(FilePickerDelegate filePickerDelegate, String str, String str2) {
        if (filePickerDelegate.ToggleMessage != null) {
            filePickerDelegate.IsEnabledMessage(false);
            filePickerDelegate.ToggleMessage.error(str, str2, null);
            filePickerDelegate.ToggleMessage = null;
        }
    }

    public FilePickerDelegate(final Activity activity) {
        this(activity, new PermissionManager() { // from class: com.mr.flutter.plugin.filepicker.FilePickerDelegate.1
            @Override // com.mr.flutter.plugin.filepicker.FilePickerDelegate.PermissionManager
            public final boolean ColorUtilsCompanion(String str) {
                return ActivityCompat.checkSelfPermission(activity, str) == 0;
            }

            @Override // com.mr.flutter.plugin.filepicker.FilePickerDelegate.PermissionManager
            public final void IsEnabledMessage(String str, int i) {
                ActivityCompat.FlutterError(activity, new String[]{str}, i);
            }
        });
    }

    private FilePickerDelegate(Activity activity, PermissionManager permissionManager) {
        this.FlutterError = false;
        this.ColorUtils = false;
        this.Messages_gKt = activity;
        this.ToggleMessage = null;
        this.ToggleMessageCompanion = permissionManager;
    }

    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    public boolean onActivityResult(int i, int i2, final Intent intent) {
        if (this.WakelockPlusApiCompanion == null) {
            return false;
        }
        int i3 = ColorUtilsCompanion;
        if (i == i3 && i2 == -1) {
            IsEnabledMessage(true);
            new Thread(new Runnable() { // from class: com.mr.flutter.plugin.filepicker.FilePickerDelegate.2
                @Override // java.lang.Runnable
                public void run() {
                    Uri uri;
                    FileInfo fileInfoColorUtils;
                    if (intent != null) {
                        ArrayList arrayList = new ArrayList();
                        if (intent.getClipData() != null) {
                            int itemCount = intent.getClipData().getItemCount();
                            for (int i4 = 0; i4 < itemCount; i4++) {
                                Uri uri2 = intent.getClipData().getItemAt(i4).getUri();
                                FileInfo fileInfoColorUtils2 = FileUtils.ColorUtils(FilePickerDelegate.this.Messages_gKt, uri2, FilePickerDelegate.this.ColorUtils);
                                if (fileInfoColorUtils2 != null) {
                                    arrayList.add(fileInfoColorUtils2);
                                    uri2.getPath();
                                }
                            }
                            FilePickerDelegate.this.ColorUtils(arrayList);
                            return;
                        }
                        if (intent.getData() != null) {
                            Uri data = intent.getData();
                            if (FilePickerDelegate.this.WakelockPlusApiCompanion.equals("dir")) {
                                String strIsEnabledMessageCompanion = FileUtils.IsEnabledMessageCompanion(DocumentsContract.buildDocumentUriUsingTree(data, DocumentsContract.getTreeDocumentId(data)), FilePickerDelegate.this.Messages_gKt);
                                if (strIsEnabledMessageCompanion != null) {
                                    FilePickerDelegate.this.ColorUtils(strIsEnabledMessageCompanion);
                                    return;
                                } else {
                                    FilePickerDelegate.IsEnabledMessageCompanion(FilePickerDelegate.this, "unknown_path", "Failed to retrieve directory path.");
                                    return;
                                }
                            }
                            FileInfo fileInfoColorUtils3 = FileUtils.ColorUtils(FilePickerDelegate.this.Messages_gKt, data, FilePickerDelegate.this.ColorUtils);
                            if (fileInfoColorUtils3 != null) {
                                arrayList.add(fileInfoColorUtils3);
                            }
                            if (!arrayList.isEmpty()) {
                                FilePickerDelegate.this.ColorUtils(arrayList);
                                return;
                            } else {
                                FilePickerDelegate.IsEnabledMessageCompanion(FilePickerDelegate.this, "unknown_path", "Failed to retrieve path.");
                                return;
                            }
                        }
                        if (intent.getExtras() != null) {
                            Bundle extras = intent.getExtras();
                            if (extras.keySet().contains("selectedItems")) {
                                ArrayList<Parcelable> arrayListColorUtils = FilePickerDelegate.ColorUtils(extras);
                                if (arrayListColorUtils != null) {
                                    for (Parcelable parcelable : arrayListColorUtils) {
                                        if ((parcelable instanceof Uri) && (fileInfoColorUtils = FileUtils.ColorUtils(FilePickerDelegate.this.Messages_gKt, (uri = (Uri) parcelable), FilePickerDelegate.this.ColorUtils)) != null) {
                                            arrayList.add(fileInfoColorUtils);
                                            uri.getPath();
                                        }
                                    }
                                }
                                FilePickerDelegate.this.ColorUtils(arrayList);
                                return;
                            }
                            FilePickerDelegate.IsEnabledMessageCompanion(FilePickerDelegate.this, "unknown_path", "Failed to retrieve path from bundle.");
                            return;
                        }
                        FilePickerDelegate.IsEnabledMessageCompanion(FilePickerDelegate.this, "unknown_activity", "Unknown activity error, please fill an issue.");
                        return;
                    }
                    FilePickerDelegate.IsEnabledMessageCompanion(FilePickerDelegate.this, "unknown_activity", "Unknown activity error, please fill an issue.");
                }
            }).start();
            return true;
        }
        if (i == i3 && i2 == 0) {
            ColorUtils((Object) null);
            return true;
        }
        if (i == i3 && this.ToggleMessage != null) {
            IsEnabledMessage(false);
            this.ToggleMessage.error("unknown_activity", "Unknown activity error, please fill an issue.", null);
            this.ToggleMessage = null;
        }
        return false;
    }

    @Override // io.flutter.plugin.common.PluginRegistry.RequestPermissionsResultListener
    public boolean onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (ColorUtilsCompanion != i) {
            return false;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            IsEnabledMessageCompanion();
            return true;
        }
        if (this.ToggleMessage == null) {
            return true;
        }
        IsEnabledMessage(false);
        this.ToggleMessage.error("read_external_storage_denied", "User did not allow reading external storage", null);
        this.ToggleMessage = null;
        return true;
    }

    final void IsEnabledMessageCompanion() {
        Intent intent;
        String str = this.WakelockPlusApiCompanion;
        if (str == null) {
            return;
        }
        if (str.equals("dir")) {
            intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
        } else {
            if (this.WakelockPlusApiCompanion.equals("image/*")) {
                intent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            } else {
                intent = new Intent("android.intent.action.GET_CONTENT");
                intent.addCategory("android.intent.category.OPENABLE");
            }
            StringBuilder sb = new StringBuilder();
            sb.append(Environment.getExternalStorageDirectory().getPath());
            sb.append(File.separator);
            intent.setDataAndType(Uri.parse(sb.toString()), this.WakelockPlusApiCompanion);
            intent.setType(this.WakelockPlusApiCompanion);
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", this.FlutterError);
            intent.putExtra("multi-pick", this.FlutterError);
            if (this.WakelockPlusApiCompanion.contains(",")) {
                this.IsEnabledMessageCompanion = this.WakelockPlusApiCompanion.split(",");
            }
            String[] strArr = this.IsEnabledMessageCompanion;
            if (strArr != null) {
                intent.putExtra("android.intent.extra.MIME_TYPES", strArr);
            }
        }
        if (intent.resolveActivity(this.Messages_gKt.getPackageManager()) != null) {
            this.Messages_gKt.startActivityForResult(intent, ColorUtilsCompanion);
        } else if (this.ToggleMessage != null) {
            IsEnabledMessage(false);
            this.ToggleMessage.error("invalid_format_type", "Can't handle the provided file type.", null);
            this.ToggleMessage = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ColorUtils(Object obj) {
        IsEnabledMessage(false);
        if (this.ToggleMessage != null) {
            if (obj != null && !(obj instanceof String)) {
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) obj).iterator();
                while (it.hasNext()) {
                    arrayList.add(((FileInfo) it.next()).FlutterError());
                }
                obj = arrayList;
            }
            this.ToggleMessage.success(obj);
            this.ToggleMessage = null;
        }
    }

    private void IsEnabledMessage(final boolean z) {
        if (this.IsEnabledMessage == null || this.WakelockPlusApiCompanion.equals("dir")) {
            return;
        }
        new Handler(Looper.getMainLooper()) { // from class: com.mr.flutter.plugin.filepicker.FilePickerDelegate.3
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                FilePickerDelegate.this.IsEnabledMessage.success(Boolean.valueOf(z));
            }
        }.obtainMessage().sendToTarget();
    }
}
