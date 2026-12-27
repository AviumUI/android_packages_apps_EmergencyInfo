/*
 * Copyright (C) 2017 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.android.emergency.edit;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import com.android.internal.annotations.VisibleForTesting;
import com.android.settingslib.collapsingtoolbar.CollapsingToolbarBaseActivity;

/** Activity for editing medical information. */
public class EditMedicalInfoActivity extends CollapsingToolbarBaseActivity {
    private EditMedicalInfoFragment mEditInfoFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // We only add a new EditInfoFragment if no fragment is restored.
        final int contentFrameId = com.android.settingslib.collapsingtoolbar.R.id.content_frame;
        Fragment fragment = getSupportFragmentManager().findFragmentById(contentFrameId);
        if (fragment == null) {
            mEditInfoFragment = new EditMedicalInfoFragment();
            getSupportFragmentManager().beginTransaction()
                    .add(contentFrameId, mEditInfoFragment)
                    .commit();
        } else {
            mEditInfoFragment = (EditMedicalInfoFragment) fragment;
        }
    }

    @VisibleForTesting
    public EditMedicalInfoFragment getFragment() {
        return mEditInfoFragment;
    }
}
