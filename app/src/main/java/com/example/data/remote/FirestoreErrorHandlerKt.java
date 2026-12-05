package com.example.data.remote;

import android.util.Log;
import com.google.firebase.Firebase;
import com.google.firebase.auth.AuthKt;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.UserInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: FirestoreErrorHandler.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a$\u0010\u0000\u001a\u00020\u00012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001¨\u0006\b"}, d2 = {"handleFirestoreError", "", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "operationType", "Lcom/example/data/remote/OperationType;", "path", "app"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes7.dex */
public final class FirestoreErrorHandlerKt {
    public static final String handleFirestoreError(Exception exception, OperationType operationType, String path) {
        List providerInfoList;
        Iterable providerData;
        Intrinsics.checkNotNullParameter(exception, "exception");
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        FirebaseUser currentUser = AuthKt.getAuth(Firebase.INSTANCE).getCurrentUser();
        if (currentUser == null || (providerData = currentUser.getProviderData()) == null) {
            providerInfoList = CollectionsKt.emptyList();
        } else {
            Iterable<UserInfo> iterable = providerData;
            Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            for (UserInfo userInfo : iterable) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("providerId", userInfo.getProviderId());
                jSONObject.put("email", userInfo.getEmail());
                arrayList.add(jSONObject);
            }
            providerInfoList = (List) arrayList;
        }
        JSONObject authInfoJson = new JSONObject();
        authInfoJson.put("userId", currentUser != null ? currentUser.getUid() : null);
        authInfoJson.put("email", currentUser != null ? currentUser.getEmail() : null);
        authInfoJson.put("emailVerified", currentUser != null ? Boolean.valueOf(currentUser.isEmailVerified()) : null);
        authInfoJson.put("tenantId", currentUser != null ? currentUser.getTenantId() : null);
        authInfoJson.put("providerInfo", new JSONArray((Collection) providerInfoList));
        JSONObject errorInfoJson = new JSONObject();
        String message = exception.getMessage();
        if (message == null) {
            message = exception.toString();
        }
        errorInfoJson.put("error", message);
        errorInfoJson.put("operationType", operationType.getValue());
        errorInfoJson.put("path", path);
        errorInfoJson.put("authInfo", authInfoJson);
        String jsonString = errorInfoJson.toString();
        Intrinsics.checkNotNullExpressionValue(jsonString, "toString(...)");
        Log.e("FirestoreError", "Firestore Error: " + jsonString);
        return jsonString;
    }
}
