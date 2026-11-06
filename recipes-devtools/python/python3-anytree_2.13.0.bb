SUMMARY = "Powerful and Lightweight Python Tree Data Structure with various plugins"
HOMEPAGE = "https://github.com/c0fec0de/anytree"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=e3fc50a88d0a364313df4b21ef20c29e"

PYPI_PACKAGE = "anytree"

SRC_URI += "file://0001-pyproject-Use-table-form-for-license.patch"
SRC_URI[sha256sum] = "c9d3aa6825fdd06af7ebb05b4ef291d2db63e62bb1f9b7d9b71354be9d362714"

# python_pdm.bbclass is not available in scarthgap, use python_pep517 with
# pdm-backend directly to stay compatible with both scarthgap and wrynose.
inherit pypi python_pep517 python3native python3-dir setuptools3-base

DEPENDS += "python3-pdm-backend-native"

RDEPENDS:${PN} += " \
    python3-six \
"

BBCLASSEXTEND += "native nativesdk"
