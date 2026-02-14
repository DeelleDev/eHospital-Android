(function(){function r(e,n,t){function o(i,f){if(!n[i]){if(!e[i]){var c="function"==typeof require&&require;if(!f&&c)return c(i,!0);if(u)return u(i,!0);var a=new Error("Cannot find module '"+i+"'");throw a.code="MODULE_NOT_FOUND",a}var p=n[i]={exports:{}};e[i][0].call(p.exports,function(r){var n=e[i][1][r];return o(n||r)},p,p.exports,r,e,n,t)}return n[i].exports}for(var u="function"==typeof require&&require,i=0;i<t.length;i++)o(t[i]);return o}return r})()({1:[function(require,module,exports){
/*!
 * Lunr languages, `Russian` language
 * https://github.com/MihaiValentin/lunr-languages
 *
 * Copyright 2014, Mihai Valentin
 * http://www.mozilla.org/MPL/
 */
/*!
 * based on
 * Snowball JavaScript Library v0.3
 * http://code.google.com/p/urim/
 * http://snowball.tartarus.org/
 *
 * Copyright 2010, Oleg Mazko
 * http://www.mozilla.org/MPL/
 */

/**
 * export the module via AMD, CommonJS or as a browser global
 * Export code from https://github.com/umdjs/umd/blob/master/returnExports.js
 */
;
(function(root, factory) {
  if (typeof define === 'function' && define.amd) {
    // AMD. Register as an anonymous module.
    define(factory)
  } else if (typeof exports === 'object') {
    /**
     * Node. Does not work with strict CommonJS, but
     * only CommonJS-like environments that support module.exports,
     * like Node.
     */
    module.exports = factory()
  } else {
    // Browser globals (root is window)
    factory()(root.lunr);
  }
}(this, function() {
  /**
   * Just return a value to define the module export.
   * This example returns an object, but the module
   * can return a function as the exported value.
   */
  return function(lunr) {
    /* throw error if lunr is not yet included */
    if ('undefined' === typeof lunr) {
      throw new Error('Lunr is not present. Please include / require Lunr before this script.');
    }

    /* throw error if lunr stemmer support is not yet included */
    if ('undefined' === typeof lunr.stemmerSupport) {
      throw new Error('Lunr stemmer support is not present. Please include / require Lunr stemmer support before this script.');
    }

    /* register specific locale function */
    lunr.ru = function() {
      this.pipeline.reset();
      this.pipeline.add(
        lunr.ru.trimmer,
        lunr.ru.stopWordFilter,
        lunr.ru.stemmer
      );

      // for lunr version 2
      // this is necessary so that every searched word is also stemmed before
      // in lunr <= 1 this is not needed, as it is done using the normal pipeline
      if (this.searchPipeline) {
        this.searchPipeline.reset();
        this.searchPipeline.add(lunr.ru.stemmer)
      }
    };

    /* lunr trimmer function */
    lunr.ru.wordCharacters = "\u0400-\u0484\u0487-\u052F\u1D2B\u1D78\u2DE0-\u2DFF\uA640-\uA69F\uFE2E\uFE2F";
    lunr.ru.trimmer = lunr.trimmerSupport.generateTrimmer(lunr.ru.wordCharacters);

    lunr.Pipeline.registerFunction(lunr.ru.trimmer, 'trimmer-ru');

    /* lunr stemmer function */
    lunr.ru.stemmer = (function() {
      /* create the wrapped stemmer object */
      var Among = lunr.stemmerSupport.Among,
        SnowballProgram = lunr.stemmerSupport.SnowballProgram,
        st = new function RussianStemmer() {
          var a_0 = [new Among("\u0432", -1, 1), new Among("\u0438\u0432", 0, 2),
              new Among("\u044B\u0432", 0, 2),
              new Among("\u0432\u0448\u0438", -1, 1),
              new Among("\u0438\u0432\u0448\u0438", 3, 2),
              new Among("\u044B\u0432\u0448\u0438", 3, 2),
              new Among("\u0432\u0448\u0438\u0441\u044C", -1, 1),
              new Among("\u0438\u0432\u0448\u0438\u0441\u044C", 6, 2),
              new Among("\u044B\u0432\u0448\u0438\u0441\u044C", 6, 2)
            ],
            a_1 = [
              new Among("\u0435\u0435", -1, 1), new Among("\u0438\u0435", -1, 1),
              new Among("\u043E\u0435", -1, 1), new Among("\u044B\u0435", -1, 1),
              new Among("\u0438\u043C\u0438", -1, 1),
              new Among("\u044B\u043C\u0438", -1, 1),
              new Among("\u0435\u0439", -1, 1), new Among("\u0438\u0439", -1, 1),
              new Among("\u043E\u0439", -1, 1), new Among("\u044B\u0439", -1, 1),
              new Among("\u0435\u043C", -1, 1), new Among("\u0438\u043C", -1, 1),
              new Among("\u043E\u043C", -1, 1), new Among("\u044B\u043C", -1, 1),
              new Among("\u0435\u0433\u043E", -1, 1),
              new Among("\u043E\u0433\u043E", -1, 1),
              new Among("\u0435\u043C\u0443", -1, 1),
              new Among("\u043E\u043C\u0443", -1, 1),
              new Among("\u0438\u0445", -1, 1), new Among("\u044B\u0445", -1, 1),
              new Among("\u0435\u044E", -1, 1), new Among("\u043E\u044E", -1, 1),
              new Among("\u0443\u044E", -1, 1), new Among("\u044E\u044E", -1, 1),
              new Among("\u0430\u044F", -1, 1), new Among("\u044F\u044F", -1, 1)
            ],
            a_2 = [
              new Among("\u0435\u043C", -1, 1), new Among("\u043D\u043D", -1, 1),
              new Among("\u0432\u0448", -1, 1),
              new Among("\u0438\u0432\u0448", 2, 2),
              new Among("\u044B\u0432\u0448", 2, 2), new Among("\u0449", -1, 1),
              new Among("\u044E\u0449", 5, 1),
              new Among("\u0443\u044E\u0449", 6, 2)
            ],
            a_3 = [
              new Among("\u0441\u044C", -1, 1), new Among("\u0441\u044F", -1, 1)
            ],
            a_4 = [
              new Among("\u043B\u0430", -1, 1),
              new Among("\u0438\u043B\u0430", 0, 2),
              new Among("\u044B\u043B\u0430", 0, 2),
              new Among("\u043D\u0430", -1, 1),
              new Among("\u0435\u043D\u0430", 3, 2),
              new Among("\u0435\u0442\u0435", -1, 1),
              new Among("\u0438\u0442\u0435", -1, 2),
              new Among("\u0439\u0442\u0435", -1, 1),
              new Among("\u0435\u0439\u0442\u0435", 7, 2),
              new Among("\u0443\u0439\u0442\u0435", 7, 2),
              new Among("\u043B\u0438", -1, 1),
              new Among("\u0438\u043B\u0438", 10, 2),
              new Among("\u044B\u043B\u0438", 10, 2), new Among("\u0439", -1, 1),
              new Among("\u0435\u0439", 13, 2), new Among("\u0443\u0439", 13, 2),
              new Among("\u043B", -1, 1), new Among("\u0438\u043B", 16, 2),
              new Among("\u044B\u043B", 16, 2), new Among("\u0435\u043C", -1, 1),
              new Among("\u0438\u043C", -1, 2), new Among("\u044B\u043C", -1, 2),
              new Among("\u043D", -1, 1), new Among("\u0435\u043D", 22, 2),
              new Among("\u043B\u043E", -1, 1),
              new Among("\u0438\u043B\u043E", 24, 2),
              new Among("\u044B\u043B\u043E", 24, 2),
              new Among("\u043D\u043E", -1, 1),
              new Among("\u0435\u043D\u043E", 27, 2),
              new Among("\u043D\u043D\u043E", 27, 1),
              new Among("\u0435\u0442", -1, 1),
              new Among("\u0443\u0435\u0442", 30, 2),
              new Among("\u0438\u0442", -1, 2), new Among("\u044B\u0442", -1, 2),
              new Among("\u044E\u0442", -1, 1),
              new Among("\u0443\u044E\u0442", 34, 2),
              new Among("\u044F\u0442", -1, 2), new Among("\u043D\u044B", -1, 1),
              new Among("\u0435\u043D\u044B", 37, 2),
              new Among("\u0442\u044C", -1, 1),
              new Among("\u0438\u0442\u044C", 39, 2),
              new Among("\u044B\u0442\u044C", 39, 2),
              new Among("\u0435\u0448\u044C", -1, 1),
              new Among("\u0438\u0448\u044C", -1, 2), new Among("\u044E", -1, 2),
              new Among("\u0443\u044E", 44, 2)
            ],
            a_5 = [
              new Among("\u0430", -1, 1), new Among("\u0435\u0432", -1, 1),
              new Among("\u043E\u0432", -1, 1), new Among("\u0435", -1, 1),
              new Among("\u0438\u0435", 3, 1), new Among("\u044C\u0435", 3, 1),
              new Among("\u0438", -1, 1), new Among("\u0435\u0438", 6, 1),
              new Among("\u0438\u0438", 6, 1),
              new Among("\u0430\u043C\u0438", 6, 1),
              new Among("\u044F\u043C\u0438", 6, 1),
              new Among("\u0438\u044F\u043C\u0438", 10, 1),
              new Among("\u0439", -1, 1), new Among("\u0435\u0439", 12, 1),
              new Among("\u0438\u0435\u0439", 13, 1),
              new Among("\u0438\u0439", 12, 1), new Among("\u043E\u0439", 12, 1),
              new Among("\u0430\u043C", -1, 1), new Among("\u0435\u043C", -1, 1),
              new Among("\u0438\u0435\u043C", 18, 1),
              new Among("\u043E\u043C", -1, 1), new Among("\u044F\u043C", -1, 1),
              new Among("\u0438\u044F\u043C", 21, 1), new Among("\u043E", -1, 1),
              new Among("\u0443", -1, 1), new Among("\u0430\u0445", -1, 1),
              new Among("\u044F\u0445", -1, 1),
              new Among("\u0438\u044F\u0445", 26, 1), new Among("\u044B", -1, 1),
              new Among("\u044C", -1, 1), new Among("\u044E", -1, 1),
              new Among("\u0438\u044E", 30, 1), new Among("\u044C\u044E", 30, 1),
              new Among("\u044F", -1, 1), new Among("\u0438\u044F", 33, 1),
              new Among("\u044C\u044F", 33, 1)
            ],
            a_6 = [
              new Among("\u043E\u0441\u0442", -1, 1),
              new Among("\u043E\u0441\u0442\u044C", -1, 1)
            ],
            a_7 = [
              new Among("\u0435\u0439\u0448\u0435", -1, 1),
              new Among("\u043D", -1, 2), new Among("\u0435\u0439\u0448", -1, 1),
              new Among("\u044C", -1, 3)
            ],
            g_v = [33, 65, 8, 232],
            I_p2, I_pV, sbp = new SnowballProgram();
          this.setCurrent = function(word) {
            sbp.setCurrent(word);
          };
          this.getCurrent = function() {
            return sbp.getCurrent();
          };

          function habr3() {
            while (!sbp.in_grouping(g_v, 1072, 1103)) {
              if (sbp.cursor >= sbp.limit)
                return false;
              sbp.cursor++;
            }
            return true;
          }

          function habr4() {
            while (!sbp.out_grouping(g_v, 1072, 1103)) {
              if (sbp.cursor >= sbp.limit)
                return false;
              sbp.cursor++;
            }
            return true;
          }

          function r_mark_regions() {
            I_pV = sbp.limit;
            I_p2 = I_pV;
            if (habr3()) {
              I_pV = sbp.cursor;
              if (habr4())
                if (habr3())
                  if (habr4())
                    I_p2 = sbp.cursor;
            }
          }

          function r_R2() {
            return I_p2 <= sbp.cursor;
          }

          function habr2(a, n) {
            var among_var, v_1;
            sbp.ket = sbp.cursor;
            among_var = sbp.find_among_b(a, n);
            if (among_var) {
              sbp.bra = sbp.cursor;
              switch (among_var) {
                case 1:
                  v_1 = sbp.limit - sbp.cursor;
                  if (!sbp.eq_s_b(1, "\u0430")) {
                    sbp.cursor = sbp.limit - v_1;
                    if (!sbp.eq_s_b(1, "\u044F"))
                      return false;
                  }
                case 2:
                  sbp.slice_del();
                  break;
              }
              return true;
            }
            return false;
          }

          function r_perfective_gerund() {
            return habr2(a_0, 9);
          }

          function habr1(a, n) {
            var among_var;
            sbp.ket = sbp.cursor;
            among_var = sbp.find_among_b(a, n);
            if (among_var) {
              sbp.bra = sbp.cursor;
              if (among_var == 1)
                sbp.slice_del();
              return true;
            }
            return false;
          }

          function r_adjective() {
            return habr1(a_1, 26);
          }

          function r_adjectival() {
            var among_var;
            if (r_adjective()) {
              habr2(a_2, 8);
              return true;
            }
            return false;
          }

          function r_reflexive() {
            return habr1(a_3, 2);
          }

          function r_verb() {
            return habr2(a_4, 46);
          }

          function r_noun() {
            habr1(a_5, 36);
          }

          function r_derivational() {
            var among_var;
            sbp.ket = sbp.cursor;
            among_var = sbp.find_among_b(a_6, 2);
            if (among_var) {
              sbp.bra = sbp.cursor;
              if (r_R2() && among_var == 1)
                sbp.slice_del();
            }
          }

          function r_tidy_up() {
            var among_var;
            sbp.ket = sbp.cursor;
            among_var = sbp.find_among_b(a_7, 4);
            if (among_var) {
              sbp.bra = sbp.cursor;
              switch (among_var) {
                case 1:
                  sbp.slice_del();
                  sbp.ket = sbp.cursor;
                  if (!sbp.eq_s_b(1, "\u043D"))
                    break;
                  sbp.bra = sbp.cursor;
                case 2:
                  if (!sbp.eq_s_b(1, "\u043D"))
                    break;
                case 3:
                  sbp.slice_del();
                  break;
              }
            }
          }
          this.stem = function() {
            r_mark_regions();
            sbp.cursor = sbp.limit;
            if (sbp.cursor < I_pV)
              return false;
            sbp.limit_backward = I_pV;
            if (!r_perfective_gerund()) {
              sbp.cursor = sbp.limit;
              if (!r_reflexive())
                sbp.cursor = sbp.limit;
              if (!r_adjectival()) {
                sbp.cursor = sbp.limit;
                if (!r_verb()) {
                  sbp.cursor = sbp.limit;
                  r_noun();
                }
              }
            }
            sbp.cursor = sbp.limit;
            sbp.ket = sbp.cursor;
            if (sbp.eq_s_b(1, "\u0438")) {
              sbp.bra = sbp.cursor;
              sbp.slice_del();
            } else
              sbp.cursor = sbp.limit;
            r_derivational();
            sbp.cursor = sbp.limit;
            r_tidy_up();
            return true;
          }
        };

      /* and return a function that stems a word for the current locale */
      return function(token) {
        // for lunr version 2
        if (typeof token.update === "function") {
          return token.update(function(word) {
            st.setCurrent(word);
            st.stem();
            return st.getCurrent();
          })
        } else { // for lunr version <= 1
          st.setCurrent(token);
          st.stem();
          return st.getCurrent();
        }
      }
    })();

    lunr.Pipeline.registerFunction(lunr.ru.stemmer, 'stemmer-ru');

    lunr.ru.stopWordFilter = lunr.generateStopWordFilter('алло без близко более больше будем будет будете будешь будто буду будут будь бы бывает бывь был была были было быть в важная важное важные важный вам вами вас ваш ваша ваше ваши вверх вдали вдруг ведь везде весь вниз внизу во вокруг вон восемнадцатый восемнадцать восемь восьмой вот впрочем времени время все всегда всего всем всеми всему всех всею всю всюду вся всё второй вы г где говорил говорит год года году да давно даже далеко дальше даром два двадцатый двадцать две двенадцатый двенадцать двух девятнадцатый девятнадцать девятый девять действительно дел день десятый десять для до довольно долго должно другая другие других друго другое другой е его ее ей ему если есть еще ещё ею её ж же жизнь за занят занята занято заняты затем зато зачем здесь значит и из или им именно иметь ими имя иногда их к каждая каждое каждые каждый кажется как какая какой кем когда кого ком кому конечно которая которого которой которые который которых кроме кругом кто куда лет ли лишь лучше люди м мало между меля менее меньше меня миллионов мимо мира мне много многочисленная многочисленное многочисленные многочисленный мной мною мог могут мож может можно можхо мои мой мор мочь моя моё мы на наверху над надо назад наиболее наконец нам нами нас начала наш наша наше наши не него недавно недалеко нее ней нельзя нем немного нему непрерывно нередко несколько нет нею неё ни нибудь ниже низко никогда никуда ними них ничего но ну нужно нх о об оба обычно один одиннадцатый одиннадцать однажды однако одного одной около он она они оно опять особенно от отовсюду отсюда очень первый перед по под пожалуйста позже пока пор пора после посреди потом потому почему почти прекрасно при про просто против процентов пятнадцатый пятнадцать пятый пять раз разве рано раньше рядом с сам сама сами самим самими самих само самого самой самом самому саму свое своего своей свои своих свою сеаой себе себя сегодня седьмой сейчас семнадцатый семнадцать семь сих сказал сказала сказать сколько слишком сначала снова со собой собою совсем спасибо стал суть т та так такая также такие такое такой там твой твоя твоё те тебе тебя тем теми теперь тех то тобой тобою тогда того тоже только том тому тот тою третий три тринадцатый тринадцать ту туда тут ты тысяч у уж уже уметь хорошо хотеть хоть хотя хочешь часто чаще чего человек чем чему через четвертый четыре четырнадцатый четырнадцать что чтоб чтобы чуть шестнадцатый шестнадцать шестой шесть эта эти этим этими этих это этого этой этом этому этот эту я ﻿а'.split(' '));

    lunr.Pipeline.registerFunction(lunr.ru.stopWordFilter, 'stopWordFilter-ru');
  };
}))
},{}],2:[function(require,module,exports){
(function (global){
'use strict';

var rh = global.rh;
var lunrlang = require('../../node_modules/lunr-languages/lunr.ru.js');
rh._.exports(lunrlang);

}).call(this,typeof global !== "undefined" ? global : typeof self !== "undefined" ? self : typeof window !== "undefined" ? window : {})

},{"../../node_modules/lunr-languages/lunr.ru.js":1}]},{},[2])
//# sourceMappingURL=data:application/json;charset=utf-8;base64,eyJ2ZXJzaW9uIjozLCJzb3VyY2VzIjpbIm5vZGVfbW9kdWxlcy9icm93c2VyLXBhY2svX3ByZWx1ZGUuanMiLCJub2RlX21vZHVsZXMvbHVuci1sYW5ndWFnZXMvbHVuci5ydS5qcyIsInNyYy9sYW5ndWFnZXMvcnUuanM2Il0sIm5hbWVzIjpbXSwibWFwcGluZ3MiOiJBQUFBO0FDQUE7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7QUFDQTtBQUNBO0FBQ0E7Ozs7O0FDdFlBLElBQUksS0FBSyxPQUFPLEVBQWhCO0FBQ0EsSUFBSSxXQUFXLFFBQVEsOENBQVIsQ0FBZjtBQUNBLEdBQUcsQ0FBSCxDQUFLLE9BQUwsQ0FBYSxRQUFiIiwiZmlsZSI6ImdlbmVyYXRlZC5qcyIsInNvdXJjZVJvb3QiOiIiLCJzb3VyY2VzQ29udGVudCI6WyIoZnVuY3Rpb24oKXtmdW5jdGlvbiByKGUsbix0KXtmdW5jdGlvbiBvKGksZil7aWYoIW5baV0pe2lmKCFlW2ldKXt2YXIgYz1cImZ1bmN0aW9uXCI9PXR5cGVvZiByZXF1aXJlJiZyZXF1aXJlO2lmKCFmJiZjKXJldHVybiBjKGksITApO2lmKHUpcmV0dXJuIHUoaSwhMCk7dmFyIGE9bmV3IEVycm9yKFwiQ2Fubm90IGZpbmQgbW9kdWxlICdcIitpK1wiJ1wiKTt0aHJvdyBhLmNvZGU9XCJNT0RVTEVfTk9UX0ZPVU5EXCIsYX12YXIgcD1uW2ldPXtleHBvcnRzOnt9fTtlW2ldWzBdLmNhbGwocC5leHBvcnRzLGZ1bmN0aW9uKHIpe3ZhciBuPWVbaV1bMV1bcl07cmV0dXJuIG8obnx8cil9LHAscC5leHBvcnRzLHIsZSxuLHQpfXJldHVybiBuW2ldLmV4cG9ydHN9Zm9yKHZhciB1PVwiZnVuY3Rpb25cIj09dHlwZW9mIHJlcXVpcmUmJnJlcXVpcmUsaT0wO2k8dC5sZW5ndGg7aSsrKW8odFtpXSk7cmV0dXJuIG99cmV0dXJuIHJ9KSgpIiwiLyohXG4gKiBMdW5yIGxhbmd1YWdlcywgYFJ1c3NpYW5gIGxhbmd1YWdlXG4gKiBodHRwczovL2dpdGh1Yi5jb20vTWloYWlWYWxlbnRpbi9sdW5yLWxhbmd1YWdlc1xuICpcbiAqIENvcHlyaWdodCAyMDE0LCBNaWhhaSBWYWxlbnRpblxuICogaHR0cDovL3d3dy5tb3ppbGxhLm9yZy9NUEwvXG4gKi9cbi8qIVxuICogYmFzZWQgb25cbiAqIFNub3diYWxsIEphdmFTY3JpcHQgTGlicmFyeSB2MC4zXG4gKiBodHRwOi8vY29kZS5nb29nbGUuY29tL3AvdXJpbS9cbiAqIGh0dHA6Ly9zbm93YmFsbC50YXJ0YXJ1cy5vcmcvXG4gKlxuICogQ29weXJpZ2h0IDIwMTAsIE9sZWcgTWF6a29cbiAqIGh0dHA6Ly93d3cubW96aWxsYS5vcmcvTVBML1xuICovXG5cbi8qKlxuICogZXhwb3J0IHRoZSBtb2R1bGUgdmlhIEFNRCwgQ29tbW9uSlMgb3IgYXMgYSBicm93c2VyIGdsb2JhbFxuICogRXhwb3J0IGNvZGUgZnJvbSBodHRwczovL2dpdGh1Yi5jb20vdW1kanMvdW1kL2Jsb2IvbWFzdGVyL3JldHVybkV4cG9ydHMuanNcbiAqL1xuO1xuKGZ1bmN0aW9uKHJvb3QsIGZhY3RvcnkpIHtcbiAgaWYgKHR5cGVvZiBkZWZpbmUgPT09ICdmdW5jdGlvbicgJiYgZGVmaW5lLmFtZCkge1xuICAgIC8vIEFNRC4gUmVnaXN0ZXIgYXMgYW4gYW5vbnltb3VzIG1vZHVsZS5cbiAgICBkZWZpbmUoZmFjdG9yeSlcbiAgfSBlbHNlIGlmICh0eXBlb2YgZXhwb3J0cyA9PT0gJ29iamVjdCcpIHtcbiAgICAvKipcbiAgICAgKiBOb2RlLiBEb2VzIG5vdCB3b3JrIHdpdGggc3RyaWN0IENvbW1vbkpTLCBidXRcbiAgICAgKiBvbmx5IENvbW1vbkpTLWxpa2UgZW52aXJvbm1lbnRzIHRoYXQgc3VwcG9ydCBtb2R1bGUuZXhwb3J0cyxcbiAgICAgKiBsaWtlIE5vZGUuXG4gICAgICovXG4gICAgbW9kdWxlLmV4cG9ydHMgPSBmYWN0b3J5KClcbiAgfSBlbHNlIHtcbiAgICAvLyBCcm93c2VyIGdsb2JhbHMgKHJvb3QgaXMgd2luZG93KVxuICAgIGZhY3RvcnkoKShyb290Lmx1bnIpO1xuICB9XG59KHRoaXMsIGZ1bmN0aW9uKCkge1xuICAvKipcbiAgICogSnVzdCByZXR1cm4gYSB2YWx1ZSB0byBkZWZpbmUgdGhlIG1vZHVsZSBleHBvcnQuXG4gICAqIFRoaXMgZXhhbXBsZSByZXR1cm5zIGFuIG9iamVjdCwgYnV0IHRoZSBtb2R1bGVcbiAgICogY2FuIHJldHVybiBhIGZ1bmN0aW9uIGFzIHRoZSBleHBvcnRlZCB2YWx1ZS5cbiAgICovXG4gIHJldHVybiBmdW5jdGlvbihsdW5yKSB7XG4gICAgLyogdGhyb3cgZXJyb3IgaWYgbHVuciBpcyBub3QgeWV0IGluY2x1ZGVkICovXG4gICAgaWYgKCd1bmRlZmluZWQnID09PSB0eXBlb2YgbHVucikge1xuICAgICAgdGhyb3cgbmV3IEVycm9yKCdMdW5yIGlzIG5vdCBwcmVzZW50LiBQbGVhc2UgaW5jbHVkZSAvIHJlcXVpcmUgTHVuciBiZWZvcmUgdGhpcyBzY3JpcHQuJyk7XG4gICAgfVxuXG4gICAgLyogdGhyb3cgZXJyb3IgaWYgbHVuciBzdGVtbWVyIHN1cHBvcnQgaXMgbm90IHlldCBpbmNsdWRlZCAqL1xuICAgIGlmICgndW5kZWZpbmVkJyA9PT0gdHlwZW9mIGx1bnIuc3RlbW1lclN1cHBvcnQpIHtcbiAgICAgIHRocm93IG5ldyBFcnJvcignTHVuciBzdGVtbWVyIHN1cHBvcnQgaXMgbm90IHByZXNlbnQuIFBsZWFzZSBpbmNsdWRlIC8gcmVxdWlyZSBMdW5yIHN0ZW1tZXIgc3VwcG9ydCBiZWZvcmUgdGhpcyBzY3JpcHQuJyk7XG4gICAgfVxuXG4gICAgLyogcmVnaXN0ZXIgc3BlY2lmaWMgbG9jYWxlIGZ1bmN0aW9uICovXG4gICAgbHVuci5ydSA9IGZ1bmN0aW9uKCkge1xuICAgICAgdGhpcy5waXBlbGluZS5yZXNldCgpO1xuICAgICAgdGhpcy5waXBlbGluZS5hZGQoXG4gICAgICAgIGx1bnIucnUudHJpbW1lcixcbiAgICAgICAgbHVuci5ydS5zdG9wV29yZEZpbHRlcixcbiAgICAgICAgbHVuci5ydS5zdGVtbWVyXG4gICAgICApO1xuXG4gICAgICAvLyBmb3IgbHVuciB2ZXJzaW9uIDJcbiAgICAgIC8vIHRoaXMgaXMgbmVjZXNzYXJ5IHNvIHRoYXQgZXZlcnkgc2VhcmNoZWQgd29yZCBpcyBhbHNvIHN0ZW1tZWQgYmVmb3JlXG4gICAgICAvLyBpbiBsdW5yIDw9IDEgdGhpcyBpcyBub3QgbmVlZGVkLCBhcyBpdCBpcyBkb25lIHVzaW5nIHRoZSBub3JtYWwgcGlwZWxpbmVcbiAgICAgIGlmICh0aGlzLnNlYXJjaFBpcGVsaW5lKSB7XG4gICAgICAgIHRoaXMuc2VhcmNoUGlwZWxpbmUucmVzZXQoKTtcbiAgICAgICAgdGhpcy5zZWFyY2hQaXBlbGluZS5hZGQobHVuci5ydS5zdGVtbWVyKVxuICAgICAgfVxuICAgIH07XG5cbiAgICAvKiBsdW5yIHRyaW1tZXIgZnVuY3Rpb24gKi9cbiAgICBsdW5yLnJ1LndvcmRDaGFyYWN0ZXJzID0gXCJcXHUwNDAwLVxcdTA0ODRcXHUwNDg3LVxcdTA1MkZcXHUxRDJCXFx1MUQ3OFxcdTJERTAtXFx1MkRGRlxcdUE2NDAtXFx1QTY5RlxcdUZFMkVcXHVGRTJGXCI7XG4gICAgbHVuci5ydS50cmltbWVyID0gbHVuci50cmltbWVyU3VwcG9ydC5nZW5lcmF0ZVRyaW1tZXIobHVuci5ydS53b3JkQ2hhcmFjdGVycyk7XG5cbiAgICBsdW5yLlBpcGVsaW5lLnJlZ2lzdGVyRnVuY3Rpb24obHVuci5ydS50cmltbWVyLCAndHJpbW1lci1ydScpO1xuXG4gICAgLyogbHVuciBzdGVtbWVyIGZ1bmN0aW9uICovXG4gICAgbHVuci5ydS5zdGVtbWVyID0gKGZ1bmN0aW9uKCkge1xuICAgICAgLyogY3JlYXRlIHRoZSB3cmFwcGVkIHN0ZW1tZXIgb2JqZWN0ICovXG4gICAgICB2YXIgQW1vbmcgPSBsdW5yLnN0ZW1tZXJTdXBwb3J0LkFtb25nLFxuICAgICAgICBTbm93YmFsbFByb2dyYW0gPSBsdW5yLnN0ZW1tZXJTdXBwb3J0LlNub3diYWxsUHJvZ3JhbSxcbiAgICAgICAgc3QgPSBuZXcgZnVuY3Rpb24gUnVzc2lhblN0ZW1tZXIoKSB7XG4gICAgICAgICAgdmFyIGFfMCA9IFtuZXcgQW1vbmcoXCJcXHUwNDMyXCIsIC0xLCAxKSwgbmV3IEFtb25nKFwiXFx1MDQzOFxcdTA0MzJcIiwgMCwgMiksXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0NEJcXHUwNDMyXCIsIDAsIDIpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDMyXFx1MDQ0OFxcdTA0MzhcIiwgLTEsIDEpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDM4XFx1MDQzMlxcdTA0NDhcXHUwNDM4XCIsIDMsIDIpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDRCXFx1MDQzMlxcdTA0NDhcXHUwNDM4XCIsIDMsIDIpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDMyXFx1MDQ0OFxcdTA0MzhcXHUwNDQxXFx1MDQ0Q1wiLCAtMSwgMSksXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0MzhcXHUwNDMyXFx1MDQ0OFxcdTA0MzhcXHUwNDQxXFx1MDQ0Q1wiLCA2LCAyKSxcbiAgICAgICAgICAgICAgbmV3IEFtb25nKFwiXFx1MDQ0QlxcdTA0MzJcXHUwNDQ4XFx1MDQzOFxcdTA0NDFcXHUwNDRDXCIsIDYsIDIpXG4gICAgICAgICAgICBdLFxuICAgICAgICAgICAgYV8xID0gW1xuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDM1XFx1MDQzNVwiLCAtMSwgMSksIG5ldyBBbW9uZyhcIlxcdTA0MzhcXHUwNDM1XCIsIC0xLCAxKSxcbiAgICAgICAgICAgICAgbmV3IEFtb25nKFwiXFx1MDQzRVxcdTA0MzVcIiwgLTEsIDEpLCBuZXcgQW1vbmcoXCJcXHUwNDRCXFx1MDQzNVwiLCAtMSwgMSksXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0MzhcXHUwNDNDXFx1MDQzOFwiLCAtMSwgMSksXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0NEJcXHUwNDNDXFx1MDQzOFwiLCAtMSwgMSksXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0MzVcXHUwNDM5XCIsIC0xLCAxKSwgbmV3IEFtb25nKFwiXFx1MDQzOFxcdTA0MzlcIiwgLTEsIDEpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDNFXFx1MDQzOVwiLCAtMSwgMSksIG5ldyBBbW9uZyhcIlxcdTA0NEJcXHUwNDM5XCIsIC0xLCAxKSxcbiAgICAgICAgICAgICAgbmV3IEFtb25nKFwiXFx1MDQzNVxcdTA0M0NcIiwgLTEsIDEpLCBuZXcgQW1vbmcoXCJcXHUwNDM4XFx1MDQzQ1wiLCAtMSwgMSksXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0M0VcXHUwNDNDXCIsIC0xLCAxKSwgbmV3IEFtb25nKFwiXFx1MDQ0QlxcdTA0M0NcIiwgLTEsIDEpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDM1XFx1MDQzM1xcdTA0M0VcIiwgLTEsIDEpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDNFXFx1MDQzM1xcdTA0M0VcIiwgLTEsIDEpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDM1XFx1MDQzQ1xcdTA0NDNcIiwgLTEsIDEpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDNFXFx1MDQzQ1xcdTA0NDNcIiwgLTEsIDEpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDM4XFx1MDQ0NVwiLCAtMSwgMSksIG5ldyBBbW9uZyhcIlxcdTA0NEJcXHUwNDQ1XCIsIC0xLCAxKSxcbiAgICAgICAgICAgICAgbmV3IEFtb25nKFwiXFx1MDQzNVxcdTA0NEVcIiwgLTEsIDEpLCBuZXcgQW1vbmcoXCJcXHUwNDNFXFx1MDQ0RVwiLCAtMSwgMSksXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0NDNcXHUwNDRFXCIsIC0xLCAxKSwgbmV3IEFtb25nKFwiXFx1MDQ0RVxcdTA0NEVcIiwgLTEsIDEpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDMwXFx1MDQ0RlwiLCAtMSwgMSksIG5ldyBBbW9uZyhcIlxcdTA0NEZcXHUwNDRGXCIsIC0xLCAxKVxuICAgICAgICAgICAgXSxcbiAgICAgICAgICAgIGFfMiA9IFtcbiAgICAgICAgICAgICAgbmV3IEFtb25nKFwiXFx1MDQzNVxcdTA0M0NcIiwgLTEsIDEpLCBuZXcgQW1vbmcoXCJcXHUwNDNEXFx1MDQzRFwiLCAtMSwgMSksXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0MzJcXHUwNDQ4XCIsIC0xLCAxKSxcbiAgICAgICAgICAgICAgbmV3IEFtb25nKFwiXFx1MDQzOFxcdTA0MzJcXHUwNDQ4XCIsIDIsIDIpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDRCXFx1MDQzMlxcdTA0NDhcIiwgMiwgMiksIG5ldyBBbW9uZyhcIlxcdTA0NDlcIiwgLTEsIDEpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDRFXFx1MDQ0OVwiLCA1LCAxKSxcbiAgICAgICAgICAgICAgbmV3IEFtb25nKFwiXFx1MDQ0M1xcdTA0NEVcXHUwNDQ5XCIsIDYsIDIpXG4gICAgICAgICAgICBdLFxuICAgICAgICAgICAgYV8zID0gW1xuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDQxXFx1MDQ0Q1wiLCAtMSwgMSksIG5ldyBBbW9uZyhcIlxcdTA0NDFcXHUwNDRGXCIsIC0xLCAxKVxuICAgICAgICAgICAgXSxcbiAgICAgICAgICAgIGFfNCA9IFtcbiAgICAgICAgICAgICAgbmV3IEFtb25nKFwiXFx1MDQzQlxcdTA0MzBcIiwgLTEsIDEpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDM4XFx1MDQzQlxcdTA0MzBcIiwgMCwgMiksXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0NEJcXHUwNDNCXFx1MDQzMFwiLCAwLCAyKSxcbiAgICAgICAgICAgICAgbmV3IEFtb25nKFwiXFx1MDQzRFxcdTA0MzBcIiwgLTEsIDEpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDM1XFx1MDQzRFxcdTA0MzBcIiwgMywgMiksXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0MzVcXHUwNDQyXFx1MDQzNVwiLCAtMSwgMSksXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0MzhcXHUwNDQyXFx1MDQzNVwiLCAtMSwgMiksXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0MzlcXHUwNDQyXFx1MDQzNVwiLCAtMSwgMSksXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0MzVcXHUwNDM5XFx1MDQ0MlxcdTA0MzVcIiwgNywgMiksXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0NDNcXHUwNDM5XFx1MDQ0MlxcdTA0MzVcIiwgNywgMiksXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0M0JcXHUwNDM4XCIsIC0xLCAxKSxcbiAgICAgICAgICAgICAgbmV3IEFtb25nKFwiXFx1MDQzOFxcdTA0M0JcXHUwNDM4XCIsIDEwLCAyKSxcbiAgICAgICAgICAgICAgbmV3IEFtb25nKFwiXFx1MDQ0QlxcdTA0M0JcXHUwNDM4XCIsIDEwLCAyKSwgbmV3IEFtb25nKFwiXFx1MDQzOVwiLCAtMSwgMSksXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0MzVcXHUwNDM5XCIsIDEzLCAyKSwgbmV3IEFtb25nKFwiXFx1MDQ0M1xcdTA0MzlcIiwgMTMsIDIpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDNCXCIsIC0xLCAxKSwgbmV3IEFtb25nKFwiXFx1MDQzOFxcdTA0M0JcIiwgMTYsIDIpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDRCXFx1MDQzQlwiLCAxNiwgMiksIG5ldyBBbW9uZyhcIlxcdTA0MzVcXHUwNDNDXCIsIC0xLCAxKSxcbiAgICAgICAgICAgICAgbmV3IEFtb25nKFwiXFx1MDQzOFxcdTA0M0NcIiwgLTEsIDIpLCBuZXcgQW1vbmcoXCJcXHUwNDRCXFx1MDQzQ1wiLCAtMSwgMiksXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0M0RcIiwgLTEsIDEpLCBuZXcgQW1vbmcoXCJcXHUwNDM1XFx1MDQzRFwiLCAyMiwgMiksXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0M0JcXHUwNDNFXCIsIC0xLCAxKSxcbiAgICAgICAgICAgICAgbmV3IEFtb25nKFwiXFx1MDQzOFxcdTA0M0JcXHUwNDNFXCIsIDI0LCAyKSxcbiAgICAgICAgICAgICAgbmV3IEFtb25nKFwiXFx1MDQ0QlxcdTA0M0JcXHUwNDNFXCIsIDI0LCAyKSxcbiAgICAgICAgICAgICAgbmV3IEFtb25nKFwiXFx1MDQzRFxcdTA0M0VcIiwgLTEsIDEpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDM1XFx1MDQzRFxcdTA0M0VcIiwgMjcsIDIpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDNEXFx1MDQzRFxcdTA0M0VcIiwgMjcsIDEpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDM1XFx1MDQ0MlwiLCAtMSwgMSksXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0NDNcXHUwNDM1XFx1MDQ0MlwiLCAzMCwgMiksXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0MzhcXHUwNDQyXCIsIC0xLCAyKSwgbmV3IEFtb25nKFwiXFx1MDQ0QlxcdTA0NDJcIiwgLTEsIDIpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDRFXFx1MDQ0MlwiLCAtMSwgMSksXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0NDNcXHUwNDRFXFx1MDQ0MlwiLCAzNCwgMiksXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0NEZcXHUwNDQyXCIsIC0xLCAyKSwgbmV3IEFtb25nKFwiXFx1MDQzRFxcdTA0NEJcIiwgLTEsIDEpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDM1XFx1MDQzRFxcdTA0NEJcIiwgMzcsIDIpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDQyXFx1MDQ0Q1wiLCAtMSwgMSksXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0MzhcXHUwNDQyXFx1MDQ0Q1wiLCAzOSwgMiksXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0NEJcXHUwNDQyXFx1MDQ0Q1wiLCAzOSwgMiksXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0MzVcXHUwNDQ4XFx1MDQ0Q1wiLCAtMSwgMSksXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0MzhcXHUwNDQ4XFx1MDQ0Q1wiLCAtMSwgMiksIG5ldyBBbW9uZyhcIlxcdTA0NEVcIiwgLTEsIDIpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDQzXFx1MDQ0RVwiLCA0NCwgMilcbiAgICAgICAgICAgIF0sXG4gICAgICAgICAgICBhXzUgPSBbXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0MzBcIiwgLTEsIDEpLCBuZXcgQW1vbmcoXCJcXHUwNDM1XFx1MDQzMlwiLCAtMSwgMSksXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0M0VcXHUwNDMyXCIsIC0xLCAxKSwgbmV3IEFtb25nKFwiXFx1MDQzNVwiLCAtMSwgMSksXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0MzhcXHUwNDM1XCIsIDMsIDEpLCBuZXcgQW1vbmcoXCJcXHUwNDRDXFx1MDQzNVwiLCAzLCAxKSxcbiAgICAgICAgICAgICAgbmV3IEFtb25nKFwiXFx1MDQzOFwiLCAtMSwgMSksIG5ldyBBbW9uZyhcIlxcdTA0MzVcXHUwNDM4XCIsIDYsIDEpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDM4XFx1MDQzOFwiLCA2LCAxKSxcbiAgICAgICAgICAgICAgbmV3IEFtb25nKFwiXFx1MDQzMFxcdTA0M0NcXHUwNDM4XCIsIDYsIDEpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDRGXFx1MDQzQ1xcdTA0MzhcIiwgNiwgMSksXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0MzhcXHUwNDRGXFx1MDQzQ1xcdTA0MzhcIiwgMTAsIDEpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDM5XCIsIC0xLCAxKSwgbmV3IEFtb25nKFwiXFx1MDQzNVxcdTA0MzlcIiwgMTIsIDEpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDM4XFx1MDQzNVxcdTA0MzlcIiwgMTMsIDEpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDM4XFx1MDQzOVwiLCAxMiwgMSksIG5ldyBBbW9uZyhcIlxcdTA0M0VcXHUwNDM5XCIsIDEyLCAxKSxcbiAgICAgICAgICAgICAgbmV3IEFtb25nKFwiXFx1MDQzMFxcdTA0M0NcIiwgLTEsIDEpLCBuZXcgQW1vbmcoXCJcXHUwNDM1XFx1MDQzQ1wiLCAtMSwgMSksXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0MzhcXHUwNDM1XFx1MDQzQ1wiLCAxOCwgMSksXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0M0VcXHUwNDNDXCIsIC0xLCAxKSwgbmV3IEFtb25nKFwiXFx1MDQ0RlxcdTA0M0NcIiwgLTEsIDEpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDM4XFx1MDQ0RlxcdTA0M0NcIiwgMjEsIDEpLCBuZXcgQW1vbmcoXCJcXHUwNDNFXCIsIC0xLCAxKSxcbiAgICAgICAgICAgICAgbmV3IEFtb25nKFwiXFx1MDQ0M1wiLCAtMSwgMSksIG5ldyBBbW9uZyhcIlxcdTA0MzBcXHUwNDQ1XCIsIC0xLCAxKSxcbiAgICAgICAgICAgICAgbmV3IEFtb25nKFwiXFx1MDQ0RlxcdTA0NDVcIiwgLTEsIDEpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDM4XFx1MDQ0RlxcdTA0NDVcIiwgMjYsIDEpLCBuZXcgQW1vbmcoXCJcXHUwNDRCXCIsIC0xLCAxKSxcbiAgICAgICAgICAgICAgbmV3IEFtb25nKFwiXFx1MDQ0Q1wiLCAtMSwgMSksIG5ldyBBbW9uZyhcIlxcdTA0NEVcIiwgLTEsIDEpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDM4XFx1MDQ0RVwiLCAzMCwgMSksIG5ldyBBbW9uZyhcIlxcdTA0NENcXHUwNDRFXCIsIDMwLCAxKSxcbiAgICAgICAgICAgICAgbmV3IEFtb25nKFwiXFx1MDQ0RlwiLCAtMSwgMSksIG5ldyBBbW9uZyhcIlxcdTA0MzhcXHUwNDRGXCIsIDMzLCAxKSxcbiAgICAgICAgICAgICAgbmV3IEFtb25nKFwiXFx1MDQ0Q1xcdTA0NEZcIiwgMzMsIDEpXG4gICAgICAgICAgICBdLFxuICAgICAgICAgICAgYV82ID0gW1xuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDNFXFx1MDQ0MVxcdTA0NDJcIiwgLTEsIDEpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDNFXFx1MDQ0MVxcdTA0NDJcXHUwNDRDXCIsIC0xLCAxKVxuICAgICAgICAgICAgXSxcbiAgICAgICAgICAgIGFfNyA9IFtcbiAgICAgICAgICAgICAgbmV3IEFtb25nKFwiXFx1MDQzNVxcdTA0MzlcXHUwNDQ4XFx1MDQzNVwiLCAtMSwgMSksXG4gICAgICAgICAgICAgIG5ldyBBbW9uZyhcIlxcdTA0M0RcIiwgLTEsIDIpLCBuZXcgQW1vbmcoXCJcXHUwNDM1XFx1MDQzOVxcdTA0NDhcIiwgLTEsIDEpLFxuICAgICAgICAgICAgICBuZXcgQW1vbmcoXCJcXHUwNDRDXCIsIC0xLCAzKVxuICAgICAgICAgICAgXSxcbiAgICAgICAgICAgIGdfdiA9IFszMywgNjUsIDgsIDIzMl0sXG4gICAgICAgICAgICBJX3AyLCBJX3BWLCBzYnAgPSBuZXcgU25vd2JhbGxQcm9ncmFtKCk7XG4gICAgICAgICAgdGhpcy5zZXRDdXJyZW50ID0gZnVuY3Rpb24od29yZCkge1xuICAgICAgICAgICAgc2JwLnNldEN1cnJlbnQod29yZCk7XG4gICAgICAgICAgfTtcbiAgICAgICAgICB0aGlzLmdldEN1cnJlbnQgPSBmdW5jdGlvbigpIHtcbiAgICAgICAgICAgIHJldHVybiBzYnAuZ2V0Q3VycmVudCgpO1xuICAgICAgICAgIH07XG5cbiAgICAgICAgICBmdW5jdGlvbiBoYWJyMygpIHtcbiAgICAgICAgICAgIHdoaWxlICghc2JwLmluX2dyb3VwaW5nKGdfdiwgMTA3MiwgMTEwMykpIHtcbiAgICAgICAgICAgICAgaWYgKHNicC5jdXJzb3IgPj0gc2JwLmxpbWl0KVxuICAgICAgICAgICAgICAgIHJldHVybiBmYWxzZTtcbiAgICAgICAgICAgICAgc2JwLmN1cnNvcisrO1xuICAgICAgICAgICAgfVxuICAgICAgICAgICAgcmV0dXJuIHRydWU7XG4gICAgICAgICAgfVxuXG4gICAgICAgICAgZnVuY3Rpb24gaGFicjQoKSB7XG4gICAgICAgICAgICB3aGlsZSAoIXNicC5vdXRfZ3JvdXBpbmcoZ192LCAxMDcyLCAxMTAzKSkge1xuICAgICAgICAgICAgICBpZiAoc2JwLmN1cnNvciA+PSBzYnAubGltaXQpXG4gICAgICAgICAgICAgICAgcmV0dXJuIGZhbHNlO1xuICAgICAgICAgICAgICBzYnAuY3Vyc29yKys7XG4gICAgICAgICAgICB9XG4gICAgICAgICAgICByZXR1cm4gdHJ1ZTtcbiAgICAgICAgICB9XG5cbiAgICAgICAgICBmdW5jdGlvbiByX21hcmtfcmVnaW9ucygpIHtcbiAgICAgICAgICAgIElfcFYgPSBzYnAubGltaXQ7XG4gICAgICAgICAgICBJX3AyID0gSV9wVjtcbiAgICAgICAgICAgIGlmIChoYWJyMygpKSB7XG4gICAgICAgICAgICAgIElfcFYgPSBzYnAuY3Vyc29yO1xuICAgICAgICAgICAgICBpZiAoaGFicjQoKSlcbiAgICAgICAgICAgICAgICBpZiAoaGFicjMoKSlcbiAgICAgICAgICAgICAgICAgIGlmIChoYWJyNCgpKVxuICAgICAgICAgICAgICAgICAgICBJX3AyID0gc2JwLmN1cnNvcjtcbiAgICAgICAgICAgIH1cbiAgICAgICAgICB9XG5cbiAgICAgICAgICBmdW5jdGlvbiByX1IyKCkge1xuICAgICAgICAgICAgcmV0dXJuIElfcDIgPD0gc2JwLmN1cnNvcjtcbiAgICAgICAgICB9XG5cbiAgICAgICAgICBmdW5jdGlvbiBoYWJyMihhLCBuKSB7XG4gICAgICAgICAgICB2YXIgYW1vbmdfdmFyLCB2XzE7XG4gICAgICAgICAgICBzYnAua2V0ID0gc2JwLmN1cnNvcjtcbiAgICAgICAgICAgIGFtb25nX3ZhciA9IHNicC5maW5kX2Ftb25nX2IoYSwgbik7XG4gICAgICAgICAgICBpZiAoYW1vbmdfdmFyKSB7XG4gICAgICAgICAgICAgIHNicC5icmEgPSBzYnAuY3Vyc29yO1xuICAgICAgICAgICAgICBzd2l0Y2ggKGFtb25nX3Zhcikge1xuICAgICAgICAgICAgICAgIGNhc2UgMTpcbiAgICAgICAgICAgICAgICAgIHZfMSA9IHNicC5saW1pdCAtIHNicC5jdXJzb3I7XG4gICAgICAgICAgICAgICAgICBpZiAoIXNicC5lcV9zX2IoMSwgXCJcXHUwNDMwXCIpKSB7XG4gICAgICAgICAgICAgICAgICAgIHNicC5jdXJzb3IgPSBzYnAubGltaXQgLSB2XzE7XG4gICAgICAgICAgICAgICAgICAgIGlmICghc2JwLmVxX3NfYigxLCBcIlxcdTA0NEZcIikpXG4gICAgICAgICAgICAgICAgICAgICAgcmV0dXJuIGZhbHNlO1xuICAgICAgICAgICAgICAgICAgfVxuICAgICAgICAgICAgICAgIGNhc2UgMjpcbiAgICAgICAgICAgICAgICAgIHNicC5zbGljZV9kZWwoKTtcbiAgICAgICAgICAgICAgICAgIGJyZWFrO1xuICAgICAgICAgICAgICB9XG4gICAgICAgICAgICAgIHJldHVybiB0cnVlO1xuICAgICAgICAgICAgfVxuICAgICAgICAgICAgcmV0dXJuIGZhbHNlO1xuICAgICAgICAgIH1cblxuICAgICAgICAgIGZ1bmN0aW9uIHJfcGVyZmVjdGl2ZV9nZXJ1bmQoKSB7XG4gICAgICAgICAgICByZXR1cm4gaGFicjIoYV8wLCA5KTtcbiAgICAgICAgICB9XG5cbiAgICAgICAgICBmdW5jdGlvbiBoYWJyMShhLCBuKSB7XG4gICAgICAgICAgICB2YXIgYW1vbmdfdmFyO1xuICAgICAgICAgICAgc2JwLmtldCA9IHNicC5jdXJzb3I7XG4gICAgICAgICAgICBhbW9uZ192YXIgPSBzYnAuZmluZF9hbW9uZ19iKGEsIG4pO1xuICAgICAgICAgICAgaWYgKGFtb25nX3Zhcikge1xuICAgICAgICAgICAgICBzYnAuYnJhID0gc2JwLmN1cnNvcjtcbiAgICAgICAgICAgICAgaWYgKGFtb25nX3ZhciA9PSAxKVxuICAgICAgICAgICAgICAgIHNicC5zbGljZV9kZWwoKTtcbiAgICAgICAgICAgICAgcmV0dXJuIHRydWU7XG4gICAgICAgICAgICB9XG4gICAgICAgICAgICByZXR1cm4gZmFsc2U7XG4gICAgICAgICAgfVxuXG4gICAgICAgICAgZnVuY3Rpb24gcl9hZGplY3RpdmUoKSB7XG4gICAgICAgICAgICByZXR1cm4gaGFicjEoYV8xLCAyNik7XG4gICAgICAgICAgfVxuXG4gICAgICAgICAgZnVuY3Rpb24gcl9hZGplY3RpdmFsKCkge1xuICAgICAgICAgICAgdmFyIGFtb25nX3ZhcjtcbiAgICAgICAgICAgIGlmIChyX2FkamVjdGl2ZSgpKSB7XG4gICAgICAgICAgICAgIGhhYnIyKGFfMiwgOCk7XG4gICAgICAgICAgICAgIHJldHVybiB0cnVlO1xuICAgICAgICAgICAgfVxuICAgICAgICAgICAgcmV0dXJuIGZhbHNlO1xuICAgICAgICAgIH1cblxuICAgICAgICAgIGZ1bmN0aW9uIHJfcmVmbGV4aXZlKCkge1xuICAgICAgICAgICAgcmV0dXJuIGhhYnIxKGFfMywgMik7XG4gICAgICAgICAgfVxuXG4gICAgICAgICAgZnVuY3Rpb24gcl92ZXJiKCkge1xuICAgICAgICAgICAgcmV0dXJuIGhhYnIyKGFfNCwgNDYpO1xuICAgICAgICAgIH1cblxuICAgICAgICAgIGZ1bmN0aW9uIHJfbm91bigpIHtcbiAgICAgICAgICAgIGhhYnIxKGFfNSwgMzYpO1xuICAgICAgICAgIH1cblxuICAgICAgICAgIGZ1bmN0aW9uIHJfZGVyaXZhdGlvbmFsKCkge1xuICAgICAgICAgICAgdmFyIGFtb25nX3ZhcjtcbiAgICAgICAgICAgIHNicC5rZXQgPSBzYnAuY3Vyc29yO1xuICAgICAgICAgICAgYW1vbmdfdmFyID0gc2JwLmZpbmRfYW1vbmdfYihhXzYsIDIpO1xuICAgICAgICAgICAgaWYgKGFtb25nX3Zhcikge1xuICAgICAgICAgICAgICBzYnAuYnJhID0gc2JwLmN1cnNvcjtcbiAgICAgICAgICAgICAgaWYgKHJfUjIoKSAmJiBhbW9uZ192YXIgPT0gMSlcbiAgICAgICAgICAgICAgICBzYnAuc2xpY2VfZGVsKCk7XG4gICAgICAgICAgICB9XG4gICAgICAgICAgfVxuXG4gICAgICAgICAgZnVuY3Rpb24gcl90aWR5X3VwKCkge1xuICAgICAgICAgICAgdmFyIGFtb25nX3ZhcjtcbiAgICAgICAgICAgIHNicC5rZXQgPSBzYnAuY3Vyc29yO1xuICAgICAgICAgICAgYW1vbmdfdmFyID0gc2JwLmZpbmRfYW1vbmdfYihhXzcsIDQpO1xuICAgICAgICAgICAgaWYgKGFtb25nX3Zhcikge1xuICAgICAgICAgICAgICBzYnAuYnJhID0gc2JwLmN1cnNvcjtcbiAgICAgICAgICAgICAgc3dpdGNoIChhbW9uZ192YXIpIHtcbiAgICAgICAgICAgICAgICBjYXNlIDE6XG4gICAgICAgICAgICAgICAgICBzYnAuc2xpY2VfZGVsKCk7XG4gICAgICAgICAgICAgICAgICBzYnAua2V0ID0gc2JwLmN1cnNvcjtcbiAgICAgICAgICAgICAgICAgIGlmICghc2JwLmVxX3NfYigxLCBcIlxcdTA0M0RcIikpXG4gICAgICAgICAgICAgICAgICAgIGJyZWFrO1xuICAgICAgICAgICAgICAgICAgc2JwLmJyYSA9IHNicC5jdXJzb3I7XG4gICAgICAgICAgICAgICAgY2FzZSAyOlxuICAgICAgICAgICAgICAgICAgaWYgKCFzYnAuZXFfc19iKDEsIFwiXFx1MDQzRFwiKSlcbiAgICAgICAgICAgICAgICAgICAgYnJlYWs7XG4gICAgICAgICAgICAgICAgY2FzZSAzOlxuICAgICAgICAgICAgICAgICAgc2JwLnNsaWNlX2RlbCgpO1xuICAgICAgICAgICAgICAgICAgYnJlYWs7XG4gICAgICAgICAgICAgIH1cbiAgICAgICAgICAgIH1cbiAgICAgICAgICB9XG4gICAgICAgICAgdGhpcy5zdGVtID0gZnVuY3Rpb24oKSB7XG4gICAgICAgICAgICByX21hcmtfcmVnaW9ucygpO1xuICAgICAgICAgICAgc2JwLmN1cnNvciA9IHNicC5saW1pdDtcbiAgICAgICAgICAgIGlmIChzYnAuY3Vyc29yIDwgSV9wVilcbiAgICAgICAgICAgICAgcmV0dXJuIGZhbHNlO1xuICAgICAgICAgICAgc2JwLmxpbWl0X2JhY2t3YXJkID0gSV9wVjtcbiAgICAgICAgICAgIGlmICghcl9wZXJmZWN0aXZlX2dlcnVuZCgpKSB7XG4gICAgICAgICAgICAgIHNicC5jdXJzb3IgPSBzYnAubGltaXQ7XG4gICAgICAgICAgICAgIGlmICghcl9yZWZsZXhpdmUoKSlcbiAgICAgICAgICAgICAgICBzYnAuY3Vyc29yID0gc2JwLmxpbWl0O1xuICAgICAgICAgICAgICBpZiAoIXJfYWRqZWN0aXZhbCgpKSB7XG4gICAgICAgICAgICAgICAgc2JwLmN1cnNvciA9IHNicC5saW1pdDtcbiAgICAgICAgICAgICAgICBpZiAoIXJfdmVyYigpKSB7XG4gICAgICAgICAgICAgICAgICBzYnAuY3Vyc29yID0gc2JwLmxpbWl0O1xuICAgICAgICAgICAgICAgICAgcl9ub3VuKCk7XG4gICAgICAgICAgICAgICAgfVxuICAgICAgICAgICAgICB9XG4gICAgICAgICAgICB9XG4gICAgICAgICAgICBzYnAuY3Vyc29yID0gc2JwLmxpbWl0O1xuICAgICAgICAgICAgc2JwLmtldCA9IHNicC5jdXJzb3I7XG4gICAgICAgICAgICBpZiAoc2JwLmVxX3NfYigxLCBcIlxcdTA0MzhcIikpIHtcbiAgICAgICAgICAgICAgc2JwLmJyYSA9IHNicC5jdXJzb3I7XG4gICAgICAgICAgICAgIHNicC5zbGljZV9kZWwoKTtcbiAgICAgICAgICAgIH0gZWxzZVxuICAgICAgICAgICAgICBzYnAuY3Vyc29yID0gc2JwLmxpbWl0O1xuICAgICAgICAgICAgcl9kZXJpdmF0aW9uYWwoKTtcbiAgICAgICAgICAgIHNicC5jdXJzb3IgPSBzYnAubGltaXQ7XG4gICAgICAgICAgICByX3RpZHlfdXAoKTtcbiAgICAgICAgICAgIHJldHVybiB0cnVlO1xuICAgICAgICAgIH1cbiAgICAgICAgfTtcblxuICAgICAgLyogYW5kIHJldHVybiBhIGZ1bmN0aW9uIHRoYXQgc3RlbXMgYSB3b3JkIGZvciB0aGUgY3VycmVudCBsb2NhbGUgKi9cbiAgICAgIHJldHVybiBmdW5jdGlvbih0b2tlbikge1xuICAgICAgICAvLyBmb3IgbHVuciB2ZXJzaW9uIDJcbiAgICAgICAgaWYgKHR5cGVvZiB0b2tlbi51cGRhdGUgPT09IFwiZnVuY3Rpb25cIikge1xuICAgICAgICAgIHJldHVybiB0b2tlbi51cGRhdGUoZnVuY3Rpb24od29yZCkge1xuICAgICAgICAgICAgc3Quc2V0Q3VycmVudCh3b3JkKTtcbiAgICAgICAgICAgIHN0LnN0ZW0oKTtcbiAgICAgICAgICAgIHJldHVybiBzdC5nZXRDdXJyZW50KCk7XG4gICAgICAgICAgfSlcbiAgICAgICAgfSBlbHNlIHsgLy8gZm9yIGx1bnIgdmVyc2lvbiA8PSAxXG4gICAgICAgICAgc3Quc2V0Q3VycmVudCh0b2tlbik7XG4gICAgICAgICAgc3Quc3RlbSgpO1xuICAgICAgICAgIHJldHVybiBzdC5nZXRDdXJyZW50KCk7XG4gICAgICAgIH1cbiAgICAgIH1cbiAgICB9KSgpO1xuXG4gICAgbHVuci5QaXBlbGluZS5yZWdpc3RlckZ1bmN0aW9uKGx1bnIucnUuc3RlbW1lciwgJ3N0ZW1tZXItcnUnKTtcblxuICAgIGx1bnIucnUuc3RvcFdvcmRGaWx0ZXIgPSBsdW5yLmdlbmVyYXRlU3RvcFdvcmRGaWx0ZXIoJ9Cw0LvQu9C+INCx0LXQtyDQsdC70LjQt9C60L4g0LHQvtC70LXQtSDQsdC+0LvRjNGI0LUg0LHRg9C00LXQvCDQsdGD0LTQtdGCINCx0YPQtNC10YLQtSDQsdGD0LTQtdGI0Ywg0LHRg9C00YLQviDQsdGD0LTRgyDQsdGD0LTRg9GCINCx0YPQtNGMINCx0Ysg0LHRi9Cy0LDQtdGCINCx0YvQstGMINCx0YvQuyDQsdGL0LvQsCDQsdGL0LvQuCDQsdGL0LvQviDQsdGL0YLRjCDQsiDQstCw0LbQvdCw0Y8g0LLQsNC20L3QvtC1INCy0LDQttC90YvQtSDQstCw0LbQvdGL0Lkg0LLQsNC8INCy0LDQvNC4INCy0LDRgSDQstCw0Ygg0LLQsNGI0LAg0LLQsNGI0LUg0LLQsNGI0Lgg0LLQstC10YDRhSDQstC00LDQu9C4INCy0LTRgNGD0LMg0LLQtdC00Ywg0LLQtdC30LTQtSDQstC10YHRjCDQstC90LjQtyDQstC90LjQt9GDINCy0L4g0LLQvtC60YDRg9CzINCy0L7QvSDQstC+0YHQtdC80L3QsNC00YbQsNGC0YvQuSDQstC+0YHQtdC80L3QsNC00YbQsNGC0Ywg0LLQvtGB0LXQvNGMINCy0L7RgdGM0LzQvtC5INCy0L7RgiDQstC/0YDQvtGH0LXQvCDQstGA0LXQvNC10L3QuCDQstGA0LXQvNGPINCy0YHQtSDQstGB0LXQs9C00LAg0LLRgdC10LPQviDQstGB0LXQvCDQstGB0LXQvNC4INCy0YHQtdC80YMg0LLRgdC10YUg0LLRgdC10Y4g0LLRgdGOINCy0YHRjtC00YMg0LLRgdGPINCy0YHRkSDQstGC0L7RgNC+0Lkg0LLRiyDQsyDQs9C00LUg0LPQvtCy0L7RgNC40Lsg0LPQvtCy0L7RgNC40YIg0LPQvtC0INCz0L7QtNCwINCz0L7QtNGDINC00LAg0LTQsNCy0L3QviDQtNCw0LbQtSDQtNCw0LvQtdC60L4g0LTQsNC70YzRiNC1INC00LDRgNC+0Lwg0LTQstCwINC00LLQsNC00YbQsNGC0YvQuSDQtNCy0LDQtNGG0LDRgtGMINC00LLQtSDQtNCy0LXQvdCw0LTRhtCw0YLRi9C5INC00LLQtdC90LDQtNGG0LDRgtGMINC00LLRg9GFINC00LXQstGP0YLQvdCw0LTRhtCw0YLRi9C5INC00LXQstGP0YLQvdCw0LTRhtCw0YLRjCDQtNC10LLRj9GC0YvQuSDQtNC10LLRj9GC0Ywg0LTQtdC50YHRgtCy0LjRgtC10LvRjNC90L4g0LTQtdC7INC00LXQvdGMINC00LXRgdGP0YLRi9C5INC00LXRgdGP0YLRjCDQtNC70Y8g0LTQviDQtNC+0LLQvtC70YzQvdC+INC00L7Qu9Cz0L4g0LTQvtC70LbQvdC+INC00YDRg9Cz0LDRjyDQtNGA0YPQs9C40LUg0LTRgNGD0LPQuNGFINC00YDRg9Cz0L4g0LTRgNGD0LPQvtC1INC00YDRg9Cz0L7QuSDQtSDQtdCz0L4g0LXQtSDQtdC5INC10LzRgyDQtdGB0LvQuCDQtdGB0YLRjCDQtdGJ0LUg0LXRidGRINC10Y4g0LXRkSDQtiDQttC1INC20LjQt9C90Ywg0LfQsCDQt9Cw0L3Rj9GCINC30LDQvdGP0YLQsCDQt9Cw0L3Rj9GC0L4g0LfQsNC90Y/RgtGLINC30LDRgtC10Lwg0LfQsNGC0L4g0LfQsNGH0LXQvCDQt9C00LXRgdGMINC30L3QsNGH0LjRgiDQuCDQuNC3INC40LvQuCDQuNC8INC40LzQtdC90L3QviDQuNC80LXRgtGMINC40LzQuCDQuNC80Y8g0LjQvdC+0LPQtNCwINC40YUg0Log0LrQsNC20LTQsNGPINC60LDQttC00L7QtSDQutCw0LbQtNGL0LUg0LrQsNC20LTRi9C5INC60LDQttC10YLRgdGPINC60LDQuiDQutCw0LrQsNGPINC60LDQutC+0Lkg0LrQtdC8INC60L7Qs9C00LAg0LrQvtCz0L4g0LrQvtC8INC60L7QvNGDINC60L7QvdC10YfQvdC+INC60L7RgtC+0YDQsNGPINC60L7RgtC+0YDQvtCz0L4g0LrQvtGC0L7RgNC+0Lkg0LrQvtGC0L7RgNGL0LUg0LrQvtGC0L7RgNGL0Lkg0LrQvtGC0L7RgNGL0YUg0LrRgNC+0LzQtSDQutGA0YPQs9C+0Lwg0LrRgtC+INC60YPQtNCwINC70LXRgiDQu9C4INC70LjRiNGMINC70YPRh9GI0LUg0LvRjtC00Lgg0Lwg0LzQsNC70L4g0LzQtdC20LTRgyDQvNC10LvRjyDQvNC10L3QtdC1INC80LXQvdGM0YjQtSDQvNC10L3RjyDQvNC40LvQu9C40L7QvdC+0LIg0LzQuNC80L4g0LzQuNGA0LAg0LzQvdC1INC80L3QvtCz0L4g0LzQvdC+0LPQvtGH0LjRgdC70LXQvdC90LDRjyDQvNC90L7Qs9C+0YfQuNGB0LvQtdC90L3QvtC1INC80L3QvtCz0L7Rh9C40YHQu9C10L3QvdGL0LUg0LzQvdC+0LPQvtGH0LjRgdC70LXQvdC90YvQuSDQvNC90L7QuSDQvNC90L7RjiDQvNC+0LMg0LzQvtCz0YPRgiDQvNC+0LYg0LzQvtC20LXRgiDQvNC+0LbQvdC+INC80L7QttGF0L4g0LzQvtC4INC80L7QuSDQvNC+0YAg0LzQvtGH0Ywg0LzQvtGPINC80L7RkSDQvNGLINC90LAg0L3QsNCy0LXRgNGF0YMg0L3QsNC0INC90LDQtNC+INC90LDQt9Cw0LQg0L3QsNC40LHQvtC70LXQtSDQvdCw0LrQvtC90LXRhiDQvdCw0Lwg0L3QsNC80Lgg0L3QsNGBINC90LDRh9Cw0LvQsCDQvdCw0Ygg0L3QsNGI0LAg0L3QsNGI0LUg0L3QsNGI0Lgg0L3QtSDQvdC10LPQviDQvdC10LTQsNCy0L3QviDQvdC10LTQsNC70LXQutC+INC90LXQtSDQvdC10Lkg0L3QtdC70YzQt9GPINC90LXQvCDQvdC10LzQvdC+0LPQviDQvdC10LzRgyDQvdC10L/RgNC10YDRi9Cy0L3QviDQvdC10YDQtdC00LrQviDQvdC10YHQutC+0LvRjNC60L4g0L3QtdGCINC90LXRjiDQvdC10ZEg0L3QuCDQvdC40LHRg9C00Ywg0L3QuNC20LUg0L3QuNC30LrQviDQvdC40LrQvtCz0LTQsCDQvdC40LrRg9C00LAg0L3QuNC80Lgg0L3QuNGFINC90LjRh9C10LPQviDQvdC+INC90YMg0L3Rg9C20L3QviDQvdGFINC+INC+0LEg0L7QsdCwINC+0LHRi9GH0L3QviDQvtC00LjQvSDQvtC00LjQvdC90LDQtNGG0LDRgtGL0Lkg0L7QtNC40L3QvdCw0LTRhtCw0YLRjCDQvtC00L3QsNC20LTRiyDQvtC00L3QsNC60L4g0L7QtNC90L7Qs9C+INC+0LTQvdC+0Lkg0L7QutC+0LvQviDQvtC9INC+0L3QsCDQvtC90Lgg0L7QvdC+INC+0L/Rj9GC0Ywg0L7RgdC+0LHQtdC90L3QviDQvtGCINC+0YLQvtCy0YHRjtC00YMg0L7RgtGB0Y7QtNCwINC+0YfQtdC90Ywg0L/QtdGA0LLRi9C5INC/0LXRgNC10LQg0L/QviDQv9C+0LQg0L/QvtC20LDQu9GD0LnRgdGC0LAg0L/QvtC30LbQtSDQv9C+0LrQsCDQv9C+0YAg0L/QvtGA0LAg0L/QvtGB0LvQtSDQv9C+0YHRgNC10LTQuCDQv9C+0YLQvtC8INC/0L7RgtC+0LzRgyDQv9C+0YfQtdC80YMg0L/QvtGH0YLQuCDQv9GA0LXQutGA0LDRgdC90L4g0L/RgNC4INC/0YDQviDQv9GA0L7RgdGC0L4g0L/RgNC+0YLQuNCyINC/0YDQvtGG0LXQvdGC0L7QsiDQv9GP0YLQvdCw0LTRhtCw0YLRi9C5INC/0Y/RgtC90LDQtNGG0LDRgtGMINC/0Y/RgtGL0Lkg0L/Rj9GC0Ywg0YDQsNC3INGA0LDQt9Cy0LUg0YDQsNC90L4g0YDQsNC90YzRiNC1INGA0Y/QtNC+0Lwg0YEg0YHQsNC8INGB0LDQvNCwINGB0LDQvNC4INGB0LDQvNC40Lwg0YHQsNC80LjQvNC4INGB0LDQvNC40YUg0YHQsNC80L4g0YHQsNC80L7Qs9C+INGB0LDQvNC+0Lkg0YHQsNC80L7QvCDRgdCw0LzQvtC80YMg0YHQsNC80YMg0YHQstC+0LUg0YHQstC+0LXQs9C+INGB0LLQvtC10Lkg0YHQstC+0Lgg0YHQstC+0LjRhSDRgdCy0L7RjiDRgdC10LDQvtC5INGB0LXQsdC1INGB0LXQsdGPINGB0LXQs9C+0LTQvdGPINGB0LXQtNGM0LzQvtC5INGB0LXQudGH0LDRgSDRgdC10LzQvdCw0LTRhtCw0YLRi9C5INGB0LXQvNC90LDQtNGG0LDRgtGMINGB0LXQvNGMINGB0LjRhSDRgdC60LDQt9Cw0Lsg0YHQutCw0LfQsNC70LAg0YHQutCw0LfQsNGC0Ywg0YHQutC+0LvRjNC60L4g0YHQu9C40YjQutC+0Lwg0YHQvdCw0YfQsNC70LAg0YHQvdC+0LLQsCDRgdC+INGB0L7QsdC+0Lkg0YHQvtCx0L7RjiDRgdC+0LLRgdC10Lwg0YHQv9Cw0YHQuNCx0L4g0YHRgtCw0Lsg0YHRg9GC0Ywg0YIg0YLQsCDRgtCw0Log0YLQsNC60LDRjyDRgtCw0LrQttC1INGC0LDQutC40LUg0YLQsNC60L7QtSDRgtCw0LrQvtC5INGC0LDQvCDRgtCy0L7QuSDRgtCy0L7RjyDRgtCy0L7RkSDRgtC1INGC0LXQsdC1INGC0LXQsdGPINGC0LXQvCDRgtC10LzQuCDRgtC10L/QtdGA0Ywg0YLQtdGFINGC0L4g0YLQvtCx0L7QuSDRgtC+0LHQvtGOINGC0L7Qs9C00LAg0YLQvtCz0L4g0YLQvtC20LUg0YLQvtC70YzQutC+INGC0L7QvCDRgtC+0LzRgyDRgtC+0YIg0YLQvtGOINGC0YDQtdGC0LjQuSDRgtGA0Lgg0YLRgNC40L3QsNC00YbQsNGC0YvQuSDRgtGA0LjQvdCw0LTRhtCw0YLRjCDRgtGDINGC0YPQtNCwINGC0YPRgiDRgtGLINGC0YvRgdGP0Ycg0YMg0YPQtiDRg9C20LUg0YPQvNC10YLRjCDRhdC+0YDQvtGI0L4g0YXQvtGC0LXRgtGMINGF0L7RgtGMINGF0L7RgtGPINGF0L7Rh9C10YjRjCDRh9Cw0YHRgtC+INGH0LDRidC1INGH0LXQs9C+INGH0LXQu9C+0LLQtdC6INGH0LXQvCDRh9C10LzRgyDRh9C10YDQtdC3INGH0LXRgtCy0LXRgNGC0YvQuSDRh9C10YLRi9GA0LUg0YfQtdGC0YvRgNC90LDQtNGG0LDRgtGL0Lkg0YfQtdGC0YvRgNC90LDQtNGG0LDRgtGMINGH0YLQviDRh9GC0L7QsSDRh9GC0L7QsdGLINGH0YPRgtGMINGI0LXRgdGC0L3QsNC00YbQsNGC0YvQuSDRiNC10YHRgtC90LDQtNGG0LDRgtGMINGI0LXRgdGC0L7QuSDRiNC10YHRgtGMINGN0YLQsCDRjdGC0Lgg0Y3RgtC40Lwg0Y3RgtC40LzQuCDRjdGC0LjRhSDRjdGC0L4g0Y3RgtC+0LPQviDRjdGC0L7QuSDRjdGC0L7QvCDRjdGC0L7QvNGDINGN0YLQvtGCINGN0YLRgyDRjyDvu7/QsCcuc3BsaXQoJyAnKSk7XG5cbiAgICBsdW5yLlBpcGVsaW5lLnJlZ2lzdGVyRnVuY3Rpb24obHVuci5ydS5zdG9wV29yZEZpbHRlciwgJ3N0b3BXb3JkRmlsdGVyLXJ1Jyk7XG4gIH07XG59KSkiLCJsZXQgcmggPSBnbG9iYWwucmhcclxubGV0IGx1bnJsYW5nID0gcmVxdWlyZSgnLi4vLi4vbm9kZV9tb2R1bGVzL2x1bnItbGFuZ3VhZ2VzL2x1bnIucnUuanMnKVxyXG5yaC5fLmV4cG9ydHMobHVucmxhbmcpIl19
