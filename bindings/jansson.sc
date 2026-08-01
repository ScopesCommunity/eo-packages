switch operating-system
case 'linux
    shared-library "libjansson.so"
default
    error "Unsupported OS"

using import include

header :=
    include "jansson.c"
        options ("-L" .. project-dir .. "/lib") "-ljansson"

do
    !header := header
    using header.define filter "^JSON_.+$"
    from header.define let JANSSON_MAJOR_VERSION JANSSON_MINOR_VERSION JANSSON_MICRO_VERSION JANSSON_VERSION
    from header.enum let json_error_code
    using header.extern filter "^json_(.+)$"
    using header.typedef filter "^json_.+$"

    inline error_code (err)
        code := err.text @ (JSON_ERROR_TEXT_LENGTH - 1)
        code as (storageof json_error_code) as json_error_code

    local-scope;
