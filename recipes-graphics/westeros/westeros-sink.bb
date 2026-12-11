include recipes-graphics/westeros/westeros.inc

SUMMARY = "This receipe compiles the westeros compositor gstreamer sink element"

LICENSE = "LGPLv2.1"

S = "${WORKDIR}/git"

SRC_URI = "${WESTEROS_SINK_URI}"
SRCREV_FORMAT = "westeros-sink"

#LICENSE_LOCATION = "${S}/LICENSE"
#LIC_FILES_CHKSUM = "file://${LICENSE_LOCATION};md5=8fb65319802b0c15fc9e0835350ffa02"
LIC_FILES_CHKSUM = "file://COPYING.LGPL;md5=683c7039c56b9e142f0779236233a953"

PSEUDO_IGNORE_PATHS .= ",${WORKDIR}/git"

inherit autotools pkgconfig

DEPENDS = "wayland westeros essos virtual/westeros-soc"
EXTRA_OEMAKE:append = " STAGING_INCDIR=${STAGING_INCDIR}"

#For sky
CFLAGS += "${@bb.utils.contains('DISTRO_FEATURES', 'window_mode_1080p', " -DMODE_1080P", "", d)}"
DEPENDS:append = "${@bb.utils.contains('DISTRO_FEATURES', 'westeros_sink_software_decode', ' libav', '', d)}"
CFLAGS:append = "${@bb.utils.contains('DISTRO_FEATURES', 'westeros_sink_software_decode', ' -DENABLE_SW_DECODE', '', d)}"
LDFLAGS:append = "${@bb.utils.contains('DISTRO_FEATURES', 'westeros_sink_software_decode', ' -lavcodec -lavutil', '', d)}"
SRC_URI += "file://0001-westeros-sink-1080p.patch;patchdir=."

DEPENDS += "${@bb.utils.contains('DISTRO_FEATURES', 'gstreamer1', 'gstreamer1.0-plugins-base', '', d)}"

