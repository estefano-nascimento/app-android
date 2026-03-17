package com.tencent.could.component.common.ai.clipphoto;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.tencent.could.component.common.ai.utils.ImageCompressUtils;
import com.tencent.could.component.common.ai.utils.ThreadPoolUtil;
import java.io.File;

/* JADX INFO: loaded from: classes10.dex */
public class ClipPhotoHolder {
    public static final int COMPASS_IMAGE_MAX_SIZE = 1024;
    public static final int REQUEST_CODE_CLIP_PHOTO = 3000;
    public static final int REQUEST_CODE_SELECT_PHOTO = 2000;
    public static final String TAG = "ClipPhotoHolder";
    public File cacheCropFile;
    public boolean isNeedClip;
    public ClipPhotoEventListener listener;
    public Uri uriTempFile;
    public boolean isReturnOnlyUri = false;
    public int compassImageSize = 1024;
    public int compressLevel = 1;
    public Point minPhotoSize = null;

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] compressFromBitMapCheckDegree(Activity activity) {
        String path = ImageCompressUtils.getPath(activity, this.uriTempFile);
        int bitmapDegree = !TextUtils.isEmpty(path) ? ImageCompressUtils.getBitmapDegree(path) : 0;
        Point point = this.minPhotoSize;
        if (point != null && (bitmapDegree == 90 || bitmapDegree == 270)) {
            point = new Point(point.y, point.x);
        }
        Bitmap bitmapRotateBitmapByDegree = ImageCompressUtils.rotateBitmapByDegree(ImageCompressUtils.createBitMapByUri(activity, this.uriTempFile, this.compressLevel, point), bitmapDegree);
        byte[] bArrCompressBitmap = ImageCompressUtils.compressBitmap(bitmapRotateBitmapByDegree, this.compassImageSize, this.compressLevel);
        if (bitmapRotateBitmapByDegree != null) {
            bitmapRotateBitmapByDegree.recycle();
        }
        return bArrCompressBitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] compressFromBitMapDoNotNeedCheckDegree(Activity activity) {
        Bitmap bitmapCreateBitMapByUri = ImageCompressUtils.createBitMapByUri(activity, this.uriTempFile, this.compressLevel, this.minPhotoSize);
        byte[] bArrCompressBitmap = ImageCompressUtils.compressBitmap(bitmapCreateBitMapByUri, this.compassImageSize, this.compressLevel);
        if (bitmapCreateBitMapByUri != null) {
            bitmapCreateBitMapByUri.recycle();
        }
        return bArrCompressBitmap;
    }

    private void sendOnlySelectPhoto(Activity activity, Intent intent) {
        this.uriTempFile = intent.getData();
        dealWithAfterClipPhoto(activity, false);
    }

    public void startSelectAlbum(Activity activity, boolean z) {
        startSelectAlbum(activity, z, 1024);
    }

    private void dealWithAfterClipPhoto(final Activity activity, final boolean z) {
        ClipPhotoEventListener clipPhotoEventListener = this.listener;
        if (clipPhotoEventListener != null) {
            clipPhotoEventListener.doStartCompressImage();
        }
        ThreadPoolUtil.getInstance().addWork(new Runnable() { // from class: com.tencent.could.component.common.ai.clipphoto.ClipPhotoHolder.1
            @Override // java.lang.Runnable
            public void run() {
                byte[] bArrCompressFromBitMapDoNotNeedCheckDegree;
                try {
                    if (ClipPhotoHolder.this.uriTempFile == null) {
                        ClipPhotoHolder.this.sendClipDismissPhotoError("get image data is null！");
                        return;
                    }
                    try {
                        bArrCompressFromBitMapDoNotNeedCheckDegree = z ? ClipPhotoHolder.this.compressFromBitMapDoNotNeedCheckDegree(activity) : ClipPhotoHolder.this.compressFromBitMapCheckDegree(activity);
                    } catch (Exception e) {
                        e.getLocalizedMessage();
                        ClipPhotoHolder.this.sendClipDismissPhotoError("clip error!");
                    }
                    if (bArrCompressFromBitMapDoNotNeedCheckDegree == null) {
                        ClipPhotoHolder.this.sendClipDismissPhotoError("clip error! bitmapBytes is null");
                    } else {
                        ClipPhotoHolder.this.sendSelectImageStr(Base64.encodeToString(bArrCompressFromBitMapDoNotNeedCheckDegree, 2));
                    }
                } finally {
                    FileUtils.deleteFile(ClipPhotoHolder.this.cacheCropFile);
                }
            }
        });
    }

    private void dealWithSelectPhotos(Activity activity, Intent intent) {
        ClipPhotoEventListener clipPhotoEventListener;
        if (intent == null) {
            sendClipDismissPhotoError("user cancel select photo!");
            return;
        }
        if (!this.isNeedClip) {
            if (!this.isReturnOnlyUri || (clipPhotoEventListener = this.listener) == null) {
                sendOnlySelectPhoto(activity, intent);
                return;
            } else {
                clipPhotoEventListener.getSelectPhotoUri(intent.getData());
                return;
            }
        }
        File fileCreateImageFile = FileUtils.createImageFile(activity, true);
        this.cacheCropFile = fileCreateImageFile;
        if (fileCreateImageFile != null) {
            Intent intent2 = new Intent("com.android.camera.action.CROP");
            intent2.addFlags(1);
            intent2.addFlags(2);
            intent2.putExtra("crop", "true");
            intent2.putExtra("scale ", true);
            intent2.putExtra("return-data", false);
            intent2.putExtra("outputFormat", Bitmap.CompressFormat.JPEG.toString());
            intent2.setDataAndType(intent.getData(), "image/*");
            if (Build.VERSION.SDK_INT >= 30) {
                Uri uri = FileUtils.uri;
                this.uriTempFile = uri;
                intent2.putExtra("output", uri);
            } else {
                Uri uriFromFile = Uri.fromFile(this.cacheCropFile);
                this.uriTempFile = uriFromFile;
                intent2.putExtra("output", uriFromFile);
            }
            try {
                activity.startActivityForResult(intent2, REQUEST_CODE_CLIP_PHOTO);
                return;
            } catch (Exception e) {
                e.getLocalizedMessage();
            }
        }
        sendOnlySelectPhoto(activity, intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendClipDismissPhotoError(String str) {
        ClipPhotoEventListener clipPhotoEventListener = this.listener;
        if (clipPhotoEventListener != null) {
            clipPhotoEventListener.sendClipPhotoError(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendSelectImageStr(String str) {
        ClipPhotoEventListener clipPhotoEventListener = this.listener;
        if (clipPhotoEventListener != null) {
            clipPhotoEventListener.sendBitmapWithBase64(str);
        }
    }

    public void startSelectAlbum(Activity activity, boolean z, int i) {
        if (activity == null) {
            sendClipDismissPhotoError("activity is null");
            return;
        }
        this.compassImageSize = i;
        this.isNeedClip = z;
        Intent intent = new Intent();
        intent.setAction("android.intent.action.PICK");
        intent.setType("image/*");
        activity.startActivityForResult(intent, 2000);
    }

    public void onActivityResult(Activity activity, int i, int i2, Intent intent) {
        if (activity == null) {
            return;
        }
        if (i == 2000) {
            if (i2 == -1) {
                dealWithSelectPhotos(activity, intent);
            } else {
                StringBuilder sb = new StringBuilder("select photo error code: ");
                sb.append(i2);
                sendClipDismissPhotoError(sb.toString());
            }
        }
        if (i == 3000) {
            if (i2 == -1) {
                dealWithAfterClipPhoto(activity, true);
                return;
            }
            StringBuilder sb2 = new StringBuilder("clip error code: ");
            sb2.append(i2);
            sendClipDismissPhotoError(sb2.toString());
        }
    }

    public void setReturnOnlyUri(boolean z) {
        this.isReturnOnlyUri = z;
    }

    public void setCompressLevel(int i) {
        this.compressLevel = i;
    }

    public void setCompressImageSize(Point point) {
        this.minPhotoSize = point;
    }

    public void setClipPhotoEventListener(ClipPhotoEventListener clipPhotoEventListener) {
        this.listener = clipPhotoEventListener;
    }

    public void release() {
        if (this.listener != null) {
            this.listener = null;
        }
    }
}
