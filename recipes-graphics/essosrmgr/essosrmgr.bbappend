CXXFLAGS:append = "${@bb.utils.contains('DISTRO_FEATURES', 'use_westeros_essrmgr_uds', ' -DUSE_ESSRMGR_UDS_IMPL', '', d)}"
