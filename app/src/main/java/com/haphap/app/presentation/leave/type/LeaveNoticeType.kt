package com.haphap.app.presentation.leave.type

enum class LeaveNoticeType(
    val title: String,
    val description: String
) {
    ACCOUNT_DELETED(
        title = "계정 정보는 탈퇴 즉시 삭제돼요.",
        description = "이름, 이메일 등 가입할 때 받은 정보는 바로 삭제되고 다시 되돌릴 수 없어요.",
    ),
    RECORD_DELETED(
        title = "내 기록도 함께 사라져요.",
        description = "지원 내역, 등록한 전형 결과, 찜한 공고, 합격카드, 합격 인증 이미지가 모두 삭제돼요.",
    ),
    SHARED_RESULT_ANONYMIZED(
        title = "공유한 결과는 익명으로 남아요.",
        description = "다른 사람들이 참고할 수 있도록, 공유한 전형 결과는 누구인지 알 수 없는 상태로 전체 집계에 남아요. 실시간 제보와 참여자 목록에는 “탈퇴한 사용자”로 표시돼요.",
    ),
    REJOIN_AS_NEW(
        title = "다시 가입하면 새 계정으로 시작해요.",
        description = "같은 계정으로 바로 다시 가입할 수 있지만, 이전 기록은 복구되지 않아요.",
    ),
    NOTIFICATION_STOPPED(
        title = "알림이 더 이상 오지 않아요.",
        description = "탈퇴하면 합합에서 보내는 모든 알림이 중단돼요.",
    ),
    LEGAL_RETENTION(
        title = "법령에 따라 일부 정보는 잠시 보관돼요.",
        description = "로그인 기록 등 접속 기록은 통신비밀보호법에 따라 3개월 동안 따로 보관한 뒤 삭제해요.",
    ),
}
