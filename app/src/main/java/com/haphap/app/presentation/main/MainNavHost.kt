package com.haphap.app.presentation.main

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import com.haphap.app.presentation.auth.navigation.authGraph
import com.haphap.app.presentation.auth.navigation.signUpCompleteGraph
import com.haphap.app.presentation.calendar.navigation.calendarGraph
import com.haphap.app.presentation.community.navigation.communityGraph
import com.haphap.app.presentation.home.navigation.homeGraph
import com.haphap.app.presentation.jobdetail.navigation.jobDetailGraph
import com.haphap.app.presentation.joblist.navigation.jobListGraph
import com.haphap.app.presentation.leave.navigation.leaveGraph
import com.haphap.app.presentation.myapplication.navigation.myApplicationGraph
import com.haphap.app.presentation.mypage.navigation.myPageGraph
import com.haphap.app.presentation.passcertification.navigation.passCertificationGraph
import com.haphap.app.presentation.passcard.navigation.passCardGraph
import com.haphap.app.presentation.register.navigation.registerGraph
import com.haphap.app.presentation.scrap.navigation.scrapListGraph
import com.haphap.app.presentation.search.navigation.searchGraph
import com.haphap.app.presentation.setting.accountinfo.navigation.accountInfoGraph
import com.haphap.app.presentation.setting.navigation.settingGraph
import com.haphap.app.presentation.splash.navigation.splashGraph

private const val NavigationAnimationDurationMillis = 700

@Composable
fun MainNavHost(
    appState: MainAppState,
    innerPadding: PaddingValues,
    isFromPush: Boolean,
) {
    val navController = appState.navController

    NavHost(
        navController = navController,
        startDestination = appState.startDestination,
        enterTransition = { fadeIn(animationSpec = tween(NavigationAnimationDurationMillis)) },
        exitTransition = { fadeOut(animationSpec = tween(NavigationAnimationDurationMillis)) },
    ) {
        splashGraph(
            innerPadding = innerPadding,
            navController = navController,
            isFromPush = isFromPush,
        )

        authGraph(
            innerPadding = innerPadding,
            navController = navController,
        )

        signUpCompleteGraph(
            innerPadding = innerPadding,
            navController = navController,
        )

        homeGraph(
            innerPadding = innerPadding,
            navController = navController,
        )

        jobListGraph(
            innerPadding = innerPadding,
            navController = navController,
        )

        jobDetailGraph(
            innerPadding = innerPadding,
            navController = navController,
        )

        registerGraph(
            innerPadding = innerPadding,
            navController = navController,
        )

        calendarGraph(
            innerPadding = innerPadding,
            navController = navController,
        )

        myPageGraph(
            innerPadding = innerPadding,
            navController = navController,
        )

        myApplicationGraph(
            innerPadding = innerPadding,
            navController = navController,
        )

        passCardGraph(
            innerPadding = innerPadding,
            navController = navController,
        )

        settingGraph(
            innerPadding = innerPadding,
            navController = navController,
        )

        accountInfoGraph(
            innerPadding = innerPadding,
            navController = navController,
        )

        leaveGraph(
            innerPadding = innerPadding,
            navController = navController,
        )

        scrapListGraph(
            innerPadding = innerPadding,
            navController = navController,
        )

        passCertificationGraph(
            innerPadding = innerPadding,
            navController = navController,
        )

        searchGraph(
            innerPadding = innerPadding,
            navController = navController,
        )

        communityGraph(
            innerPadding = innerPadding,
            navController = navController,
        )
    }
}
