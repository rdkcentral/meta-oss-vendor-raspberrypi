FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

CXXFLAGS:append = "${@bb.utils.contains('DISTRO_FEATURES', 'use_westeros_essrmgr_uds', ' -DUSE_ESSRMGR_UDS_IMPL', '', d)}"

# wayland-egl provider for RPi is now changed from wayland to wayland-default-egl.
DEPENDS:append = " wayland-default-egl"
RDEPENDS:${PN}:append = " wayland-default-egl"

SRC_URI += "${@bb.utils.contains('DISTRO_FEATURES', 'use_westeros_essrmgr_uds', ' file://essrmgr.conf ', '', d)}"
PROVIDES:append = " ${@bb.utils.contains('DISTRO_FEATURES', 'use_westeros_essrmgr_uds', ' essrmgr.conf ', '', d)}"
RPROVIDES:${PN}:append = " ${@bb.utils.contains('DISTRO_FEATURES', 'use_westeros_essrmgr_uds', ' essrmgr.conf ', '', d)}"
do_install:append() {
    if ${@bb.utils.contains('DISTRO_FEATURES', 'use_westeros_essrmgr_uds', 'true', 'false', d)}; then
        install -D -m 0644 ${WORKDIR}/essrmgr.conf ${D}${sysconfdir}/default/essrmgr.conf
    fi
}

FILES:${PN}:append = " ${sysconfdir}/default/essrmgr.conf"
