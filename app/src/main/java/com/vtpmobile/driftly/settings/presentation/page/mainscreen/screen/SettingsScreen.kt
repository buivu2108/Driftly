@file:OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)

package com.vtpmobile.driftly.settings.presentation.page.mainscreen.screen

import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.vtpmobile.driftly.R
import com.vtpmobile.driftly.avatar.AvatarBannerActivity
import com.vtpmobile.driftly.core.presentation.components.button.BackButton
import com.vtpmobile.driftly.core.presentation.components.card.RoundedCornerCard
import com.vtpmobile.driftly.navigation.LocalNavController
import com.vtpmobile.driftly.point.PointListActivity
import com.vtpmobile.driftly.prefers.AppPrefs
import com.vtpmobile.driftly.settings.presentation.components.item.PreferenceItemView
import com.vtpmobile.driftly.settings.presentation.components.shape.CardCornerShape.getRoundedShape
import com.vtpmobile.driftly.settings.presentation.event.SettingsUiEvent
import com.vtpmobile.driftly.settings.presentation.model.PreferenceGroup
import com.vtpmobile.driftly.settings.presentation.viewmodel.SettingsViewModel

@Composable
fun SettingsScreen(modifier: Modifier = Modifier, viewModel: SettingsViewModel = hiltViewModel()) {
    val navController = LocalNavController.current
    val settings = viewModel.settingsPageList

    val context = LocalContext.current


    val lifecycleOwner = LocalLifecycleOwner.current

    var avatarPos by remember { mutableIntStateOf(AppPrefs.get().applyAvatarPosition) }
    var bannerPos by remember { mutableIntStateOf(AppPrefs.get().applyBannerPosition) }

    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                avatarPos = AppPrefs.get().applyAvatarPosition
                bannerPos = AppPrefs.get().applyBannerPosition
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    LaunchedEffect(Unit) {
        viewModel.uiEvent.collect { event ->
            when (event) {
                is SettingsUiEvent.Navigate -> {
                    navController.navigate(event.route)
                }

                else -> {}
            }
        }
    }

    val listState = rememberLazyListState()
    val scrollBehavior =
        TopAppBarDefaults.pinnedScrollBehavior(rememberTopAppBarState())

    Scaffold(topBar = {
        TopAppBar(
            title = {
                Text(
                    text = stringResource(R.string.settings),
                    style = MaterialTheme.typography.titleLarge
                )
            },
            navigationIcon = { BackButton() },
            scrollBehavior = scrollBehavior,
        )
    }) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .nestedScroll(scrollBehavior.nestedScrollConnection),
            state = listState,
            contentPadding = innerPadding
        ) {

            item {
                ProfileHeader(
                    avatarPos = avatarPos,
                    bannerPos = bannerPos,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {
                SettingsActionItem(
                    title = "Avatar & Banner",
                    description = "Customize your avatar and banner",
                    icon = Icons.Outlined.Person,
                    roundedShape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
                    modifier = Modifier.animateItem(),
                    onClick = {
                        context.startActivity(Intent(context, AvatarBannerActivity::class.java))
                    }
                )
            }

            item {
                SettingsActionItem(
                    title = "Buy More Point",
                    description = "Get more points",
                    icon = Icons.Outlined.CreditCard,
                    roundedShape = RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp),
                    modifier = Modifier.animateItem(),
                    onClick = {
                        context.startActivity(Intent(context, PointListActivity::class.java))
                    }
                )
            }

            itemsIndexed(settings) { index, group ->
                when (group) {
                    is PreferenceGroup.Category -> {
                        Text(
                            text = stringResource(group.categoryNameResId),
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier
                                .animateItem()
                                .padding(horizontal = 20.dp, vertical = 25.dp)
                        )

                        group.items.forEach { item ->
                            PreferenceItemView(item = item, modifier = modifier.animateItem())
                        }
                    }

                    is PreferenceGroup.Items -> {
                        val visibleItems = group.items.filter { it.isLayoutVisible }

                        visibleItems.forEachIndexed { i, item ->
                            val shape = getRoundedShape(i, visibleItems.size)

                            PreferenceItemView(
                                item = item,
                                modifier = Modifier.animateItem(),
                                roundedShape = shape
                            )
                        }
                    }

                    else -> {}
                }
            }

            item {
                Spacer(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(25.dp)
                )
            }
        }
    }
}

@androidx.annotation.DrawableRes
private fun avatarRes(pos: Int): Int = when (pos) {
    0 -> R.drawable.avatar_01
    1 -> R.drawable.avatar_02
    2 -> R.drawable.avatar_03
    3 -> R.drawable.avatar_04
    4 -> R.drawable.avatar_05
    5 -> R.drawable.avatar_06
    6 -> R.drawable.avatar_07
    else -> R.drawable.avatar_default
}

@androidx.annotation.DrawableRes
private fun bannerRes(pos: Int): Int = when (pos) {
    0 -> R.drawable.banner_01
    1 -> R.drawable.banner_02
    2 -> R.drawable.banner_03
    3 -> R.drawable.banner_04
    4 -> R.drawable.banner_05
    5 -> R.drawable.banner_06
    6 -> R.drawable.banner_07
    else -> R.drawable.banner_default
}

@Composable
private fun ProfileHeader(
    avatarPos: Int,
    bannerPos: Int,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 8.dp, bottom = 12.dp)
    ) {
        Image(
            painter = painterResource(avatarRes(avatarPos)),
            contentDescription = null,
            modifier = Modifier
                .size(50.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(8.dp))

        Image(
            painter = painterResource(bannerRes(bannerPos)),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .clip(RoundedCornerShape(8.dp)),
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
private fun SettingsActionItem(
    title: String,
    description: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    roundedShape: RoundedCornerShape = RoundedCornerShape(16.dp)
) {
    RoundedCornerCard(
        modifier = Modifier.fillMaxWidth(),
        roundedCornerShape = roundedShape
    ) {
        Row(
            modifier = modifier
                .fillMaxWidth()
                .clickable(onClick = onClick)
                .padding(horizontal = 20.dp, vertical = 17.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(15.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = MaterialTheme.colorScheme.primary
            )

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(7.dp)
            ) {
                Text(
                    text = title,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.alpha(0.95f)
                )

                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.alpha(0.90f)
                )
            }
        }
    }
}

