
/* global PrimeFaces */

function validateIntegerValueAndFocusNext(event, next) {
    var keyCode = (event.which || event.keyCode);
    if (keyCode === 13) {
        next = PrimeFaces.escapeClientId(next);
        var element = $(next);
        if (element)
        {
            element.focus();
            element.select();

        }
    }

    if (keyCode < 48) {
        if (keyCode !== 8 && keyCode !== 9 && keyCode !== 37 && keyCode !== 39) {
            event.preventDefault();
            return false;
        }

    }
    if (keyCode > 57) {
        event.preventDefault();
        return false;
    }

    return true;
}
function validateFloatValueAndFocusNext(event, next) {
    var keyCode = event.which || event.keyCode;
    if (keyCode === 13) {
        next = PrimeFaces.escapeClientId(next);
        var element = $(next);
        if (element)
        {
            element.focus();
            element.select();
        }
    }
    if (keyCode > 57) {
        event.preventDefault();
        return false;
    }
    if (keyCode < 48) {
        if (keyCode !== 8 && keyCode !== 46 && keyCode !== 9 && keyCode !== 37 && keyCode !== 39 && keyCode !== 44) {
            event.preventDefault();
            return false;
        }
    }
    return true;
}

function focusNextOnEnter(event, next) {
    var keyCode = (event.which || event.keyCode);
    if (keyCode === 13) {
        next = PrimeFaces.escapeClientId(next);
        var element = $(next);
        if (element)
        {
            element.focus();
            element.select();
            event.preventDefault();
        } else {
            return false;
        }

    }
    return true;
}

function wizardTransform() {
//    $('ul.ui-wizard-step-titles>li.ui-wizard-step-title').each(function (e) {
//        $(this).removeClass('ui-wizard-step-title ui-corner-all ui-state-default');
//        $(this).addClass(' sigef-wizard');
//        $(this).html('<a href="#">' + $(this).html() + '</a>');
//    });
}

function rightclick(nameEvent) {
    var rightclick;
    var e = window.event;
    if (e.which)
        rightclick = (e.which === 3);
    else if (e.button)
        rightclick = (e.button === 2);
    alert(rightclick);
}

function toUpperCase(input) {
    var keynum;
    var e = window.event;
    if (window.event) { // IE
        keynum = e.keyCode;
    } else if (e.which) { // Netscape/Firefox/Opera
        keynum = e.which;
    }
    if ((keynum === 32 || keynum === 8)) {
        return;
    }
    var value = input.value;
    if (isNaN(value)) {
        var caretPos = input.selectionStart;
        input.value = value.toUpperCase();
        input.selectionStart = caretPos;
        input.selectionEnd = caretPos;
        input.ad = caretPos;
    }
}


function isNumberKey(evt) {
    var charCode = (evt.which) ? evt.which : event.keyCode;
    if ((charCode !== 46 && charCode > 31) && (charCode < 48 || charCode > 57)) {
        return false;
    } else {
        return true;
    }
}

function isNumber(evt) {
    var charCode = (evt.which) ? evt.which : event.keyCode;
    if (charCode < 48 || charCode > 57) {
        return false;
    } else {
        return true;
    }
}

function isDecimal(event) {
    // Backspace, tab, enter, end, home, left, right
    // We don't support the del key in Opera because del == . == 46.
    var controlKeys = [8, 9, 13, 35, 36, 37, 39];
    // IE doesn't support indexOf
    var isControlKey = controlKeys.join(",").match(new RegExp(event.which));
    // Some browsers just don't raise events for control keys. Easy.
    // e.g. Safari backspace.
    if (!event.which || // Control keys in most browsers. e.g. Firefox tab is 0
            (49 <= event.which && event.which <= 57) || // Always 1 through 9
            (48 === event.which && $(this).attr("value")) || // No 0 first digit
            isControlKey) { // Opera assigns values for control keys.
        return;
    } else {
        event.preventDefault();
    }
}


$(document).ready(function () {

    $(document).on('blur', 'div.compContainer input.compInput', function () {

        var value = $(this).val();
        var id = $(this).attr("id");
        var field = $(this).attr("data-field");
        var defaultValue = $(this).attr("data-default-value");
        var allValues = $(this).attr("data-all-values");
        var valorActualInput = $(this).attr("data-id");

        if (typeof valorActualInput !== "undefined" || value) {
            var idOrden = allValues.split('-');
            var idItem = -1;
            var orden = -1;

            for (var i = 0; i < idOrden.length; i++) {
                var temp = idOrden[i].split(";");
                if (temp[1] === value) {
                    idItem = temp[0];
                    orden = temp[1];
                    break;
                }
            }
            if (orden === -1) {
                value = defaultValue;
                for (var i = 0; i < idOrden.length; i++) {
                    var temp = idOrden[i].split(";");
                    if (temp[1] === value) {
                        idItem = temp[0];
                        orden = temp[1];
                        break;
                    }
                }
            } else {
                value = orden;
            }
            $(this).val(parseInt(value));

            var arr = id.split(':');
            var prefIdSelect = '';

            for (var i = 0; i < arr.length - 1; i++) {
                prefIdSelect += arr[i] + '\\:';
            }
            var idSelect = prefIdSelect + field + '-select_input';
            var idLabel = prefIdSelect + field + '-select_label';


            $("#" + idSelect).val('com.origami.sgm.entities.CtlgItem:' + idItem + ':java.lang.Long');
            $("#" + idLabel).html($("#" + idSelect).find('option:selected').text());
        } else {

            if (value) {
                var idOrden = allValues.split('-');
                var idItem = -1;
                var orden = -1;

                for (var i = 0; i < idOrden.length; i++) {
                    var temp = idOrden[i].split(";");
                    if (temp[1] === value) {
                        idItem = temp[0];
                        orden = temp[1];
                        break;
                    }
                }
                if (orden === -1) {
                    value = defaultValue;
                    for (var i = 0; i < idOrden.length; i++) {
                        var temp = idOrden[i].split(";");
                        if (temp[1] === value) {
                            idItem = temp[0];
                            orden = temp[1];
                            break;
                        }
                    }
                } else {

                    value = orden;
                }
                $(this).val(parseInt(value));

                var arr = id.split(':');
                var prefIdSelect = '';

                for (var i = 0; i < arr.length - 1; i++) {
                    prefIdSelect += arr[i] + '\\:';
                }
                var idSelect = prefIdSelect + field + '-select_input';
                var idLabel = prefIdSelect + field + '-select_label';

                $("#" + idSelect).val('com.origami.sgm.entities.CtlgItem:' + idItem + ':java.lang.Long');
                $("#" + idLabel).html($("#" + idSelect).find('option:selected').text());

            }

        }

    });

    $(document).on('change', 'div.compContainer select', function () {
        var value = $(this).val();
        var id = $(this).attr("id");
        var selector = document.getElementById(id.replace('_input', ''));
        var idInput = document.getElementById(id.replace('select_input', 'input'));
        var allValues = selector.getAttribute('data-all-values');
        var idsOrdenItems = allValues.split('-');
        var idItemArray = value.split(':');
        var idItemSeleccionado = idItemArray[1];
        var orden = -1;

        for (var i = 0; i < idsOrdenItems.length; i++) {
            var temp = idsOrdenItems[i].split(";");
            if (temp[0] === idItemSeleccionado) {
                orden = temp[1];
                break;
            }
        }
        idInput.value = (orden === -1 ? '' : parseInt(orden));
    });
/*
    var currentEvent;

    if (typeof PrimeFaces !== 'undefined') {
        PrimeFaces.widget.ContextMenu.prototype.show = function (e) {
            // Hide other context menus if any
            var visibleMenus = document.querySelectorAll('.ui-contextmenu:visible');
            for (var i = 0; i < visibleMenus.length; i++) {
                PrimeFaces.utils.hideElement(visibleMenus[i]);
            }

            if (e) {
                currentEvent = e;
            }

            var win = window,
                scrollLeft = window.pageXOffset || document.documentElement.scrollLeft,
                scrollTop = window.pageYOffset || document.documentElement.scrollTop,
                left = e.pageX,
                top = e.pageY,
                width = this.jq.outerWidth(),
                height = this.jq.outerHeight(),
                windowWidth = win.innerWidth || document.documentElement.clientWidth,
                windowHeight = win.innerHeight || document.documentElement.clientHeight;

            // Collision detection for window boundaries
            if ((left + width) > (windowWidth + scrollLeft)) {
                left = left - width;
            }
            if ((top + height) > (windowHeight + scrollTop)) {
                top = top - height;
            }

            if (this.cfg.beforeShow) {
                this.cfg.beforeShow.call(this);
            }

            this.jq.css({
                'left': left,
                'top': top,
                'z-index': ++PrimeFaces.zindex
            }).show();

            if (e) {
                e.preventDefault();
            }
        };
    }*/

    // if (typeof PrimeFaces !== 'undefined' && PrimeFaces.widget.ContextMenu) {
    //     const originalShow = PrimeFaces.widget.ContextMenu.prototype.show;
    //
    //     PrimeFaces.widget.ContextMenu.prototype.show = function(e) {
    //         // Hide other context menus
    //         document.querySelectorAll('.ui-contextmenu:visible').forEach(menu => {
    //             PrimeFaces.utils.hideElement(menu);
    //         });
    //
    //         if (e) {
    //             currentEvent = e;
    //             originalShow.call(this, e);
    //         }
    //     };
    // }

    // Lazy loading de imágenes
    document.addEventListener('DOMContentLoaded', function () {
        var lazyImages = [].slice.call(document.querySelectorAll("img.lazy"));

        if ("IntersectionObserver" in window) {
            let lazyImageObserver = new IntersectionObserver(function (entries, observer) {
                entries.forEach(function (entry) {
                    if (entry.isIntersecting) {
                        let lazyImage = entry.target;
                        lazyImage.src = lazyImage.dataset.src;
                        lazyImage.classList.remove("lazy");
                        lazyImageObserver.unobserve(lazyImage);
                    }
                });
            });

            lazyImages.forEach(function (lazyImage) {
                lazyImageObserver.observe(lazyImage);
            });
        }
    });

    let progressInterval;

    function startProgressTracking() {
        document.getElementById('exportProgress').style.display = 'block';
        progressInterval = setInterval(updateProgress, 1000);
    }

    function stopProgressTracking() {
        clearInterval(progressInterval);
        document.getElementById('exportProgress').style.display = 'none';
    }

    function updateProgress() {
        fetch('export-progress')
            .then(response => response.json())
            .then(data => {
                document.getElementById('progressBar').style.width = data.percentage + '%';
                document.getElementById('progressStatus').textContent = data.status;

                if (!data.inProgress) {
                    stopProgressTracking();
                }
            })
            .catch(error => {
                console.error('Error fetching progress:', error);
                stopProgressTracking();
            });
    }



});

