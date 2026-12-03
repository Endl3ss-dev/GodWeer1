package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.HashMap;
import java.util.Map;

public final class EntityTextureAspectRatios {
   private static final String ДШ = "textures/entity/";
   private static final String ДР = null;
   private static final String 西М = new String("textures/entity/");
   private static final String 西ч = new String(".png");
   private static final String Дз = null;
   private static final String Др = null;
   private static final String ДГ = null;
   private static final String Дт = null;
   private static final String ДА = null;
   private static final String Дг = null;
   private static final String ДЖ = null;
   private static final String ДЭ = null;
   private static final String ДЙ = null;
   private static final String ДФ = null;
   private static final String ДЮ = null;
   private static final String Дъ = null;
   private static final String ДЛ = null;
   private static final String ДO = null;
   private static final String ДТ = null;
   private static final String ДЧ = null;
   private static final String Дв = null;
   private static final String Дж = null;
   private static final String Дщ = null;
   private static final String Д7 = null;
   private static final String Дl = null;
   private static final String До = null;
   private static final String ДЪ = null;
   private static final String Дй = null;
   private static final String ДЯ = null;
   private static final String ДЦ = null;
   private static final String Д4 = null;
   private static final String Дя = null;
   private static final String Д5 = null;
   private static final String Дэ = null;
   private static final String Д2 = null;
   private static final String Д6 = null;
   private static final String Д8 = null;
   private static final String Дю = null;
   private static final String Дм = null;
   private static final String Дь = null;
   private static final String Ди = null;
   private static final String Де = null;
   private static final String ДМ = null;
   private static final String Дч = null;
   private static final String Дп = null;
   private static final String ДЫ = null;
   private static final String Д诶 = null;
   private static final String ДБ = null;
   private static final String Д西 = null;
   private static final String ДК = null;
   private static final String Д弟 = null;
   private static final String ДО = null;
   private static final String ДВ = null;
   private static final String ДЬ = null;
   private static final String ДУ = null;
   private static final String Дб = null;
   private static final String ДС = null;
   private static final String Дд = null;
   private static final String ДИ = null;
   private static final String Д9 = null;
   private static final String Дк = null;
   private static final String Д3 = null;
   private static final String Д衣 = null;
   private static final String ДХ = null;
   private static final String Д1 = null;
   private static final String Дн = null;
   private static final String Д_ = null;
   private static final String Д0 = null;
   private static final String Ду = null;
   private static final String ДI = null;
   private static final String Ды = null;
   private static final String Дш = null;
   private static final String Дц = null;
   private static final String ШЕ = null;
   private static final String ШЗ = null;
   private static final String ШН = null;
   private static final String ШЩ = null;
   private static final String Ша = null;
   private static final String Шс = null;
   private static final String Шх = null;
   private static final String Ш必 = null;
   private static final String ШП = null;
   private static final String Шф = null;
   private static final String Шл = null;
   private static final String ШД = null;
   private static final String ШШ = null;
   private static final String ШР = null;
   private static final String Шз = null;
   private static final String Шр = null;
   private static final String ШГ = null;
   private static final String Шт = null;
   private static final String ША = null;
   private static final String Шг = null;
   private static final String ШЖ = null;
   private static final String ШЭ = null;
   private static final String ШЙ = null;
   private static final String ШФ = null;
   private static final String ШЮ = null;
   private static final String Шъ = null;
   private static final String ШЛ = null;
   private static final String ШO = null;
   private static final String ШТ = null;
   private static final String ШЧ = null;
   private static final String Шв = null;
   private static final String Шж = null;
   private static final String Шщ = null;
   private static final String Ш7 = null;
   private static final String Шl = null;
   private static final String Шо = null;
   private static final String ШЪ = null;
   private static final String Шй = null;
   private static final String ШЯ = null;
   private static final String ШЦ = null;
   private static final String Ш4 = null;
   private static final String Шя = null;
   private static final String Ш5 = null;
   private static final String Шэ = null;
   private static final String Ш2 = null;
   private static final String Ш6 = null;
   private static final String Ш8 = null;
   private static final String Шю = null;
   private static final String Шм = null;
   private static final String Шь = null;
   private static final String Ши = null;
   private static final String Ше = null;
   private static final String ШМ = null;
   private static final String Шч = null;
   private static final String Шп = null;
   private static final String ШЫ = null;
   private static final String Ш诶 = null;
   private static final String ШБ = null;
   private static final String Ш西 = null;
   private static final String ШК = null;
   private static final String Ш弟 = null;
   private static final String ШО = null;
   private static final String ШВ = null;
   private static final String ШЬ = null;
   private static final String ШУ = null;
   private static final String Шб = null;
   private static final String ШС = null;
   private static final String Шд = null;
   private static final String ШИ = null;
   private static final String Ш9 = null;
   private static final String Шк = null;
   private static final String Ш3 = null;
   private static final String Ш衣 = null;
   private static final String ШХ = null;
   private static final String Ш1 = null;
   private static final String Шн = null;
   private static final String Ш_ = null;
   private static final String Ш0 = null;
   private static final String Шу = null;
   private static final String ШI = null;
   private static final String Шы = null;
   private static final String Шш = null;
   private static final String Шц = null;
   private static final String РЕ = null;
   private static final String РЗ = null;
   private static final String РН = null;
   private static final String РЩ = null;
   private static final String Ра = null;
   private static final String Рс = null;
   private static final String Рх = null;
   private static final String Р必 = null;
   private static final String РП = null;
   private static final String Рф = null;
   private static final String Рл = null;
   private static final String РД = null;
   private static final String РШ = null;
   private static final String РР = null;
   private static final String Рз = null;
   private static final String Рр = null;
   private static final String РГ = null;
   private static final String Рт = null;
   private static final String РА = null;
   private static final String Рг = null;
   private static final String РЖ = null;
   private static final String РЭ = null;
   private static final String РЙ = null;
   private static final String РФ = null;
   private static final String РЮ = null;
   private static final String Ръ = null;
   private static final String РЛ = null;
   private static final String РO = null;
   private static final String РТ = null;
   private static final String РЧ = null;
   private static final String Рв = null;
   private static final String Рж = null;
   private static final String Рщ = null;
   private static final String Р7 = null;
   private static final String Рl = null;
   private static final String Ро = null;
   private static final String РЪ = null;
   private static final String Рй = null;
   private static final String РЯ = null;
   private static final String РЦ = null;
   private static final String Р4 = null;
   private static final String Ря = null;
   private static final String Р5 = null;
   private static final String Рэ = null;
   private static final String Р2 = null;
   private static final String Р6 = null;
   private static final String Р8 = null;
   private static final String Рю = null;
   private static final String Рм = null;
   private static final String Рь = null;
   private static final String Ри = null;
   private static final String Ре = null;
   private static final String РМ = null;
   private static final String Рч = null;
   private static final String Рп = null;
   private static final String РЫ = null;
   private static final String Р诶 = null;
   private static final String РБ = null;
   private static final String Р西 = null;
   private static final String РК = null;
   private static final String Р弟 = null;
   private static final String РО = null;
   private static final String РВ = null;
   private static final String РЬ = null;
   private static final String РУ = null;
   private static final String Рб = null;
   private static final String РС = null;
   private static final String Рд = null;
   private static final String РИ = null;
   private static final String Р9 = null;
   private static final String Рк = null;
   private static final String Р3 = null;
   private static final String Р衣 = null;
   private static final String РХ = null;
   private static final String Р1 = null;
   private static final String Рн = null;
   private static final String Р_ = null;
   private static final String Р0 = null;
   private static final String Ру = null;
   private static final String РI = null;
   private static final String Ры = null;
   private static final String Рш = null;
   private static final String Рц = null;
   private static final String зЕ = null;
   private static final String зЗ = null;
   private static final String зН = null;
   private static final String зЩ = null;
   private static final String за = null;
   private static final String зс = null;
   private static final String зх = null;
   private static final String з必 = null;
   private static final String зП = null;
   private static final String зф = null;
   private static final String зл = null;
   private static final String зД = null;
   private static final String зШ = null;
   private static final String зР = null;
   private static final String зз = null;
   private static final String зр = null;
   private static final String зГ = null;
   private static final String зт = null;
   private static final String зА = null;
   private static final String зг = null;
   private static final String зЖ = null;
   private static final String зЭ = null;
   private static final String зЙ = null;
   private static final String зФ = null;
   private static final String зЮ = null;
   private static final String зъ = null;
   private static final String зЛ = null;
   private static final String зO = null;
   private static final String зТ = null;
   private static final String зЧ = null;
   private static final String зв = null;
   private static final String зж = null;
   private static final String зщ = null;
   private static final String з7 = null;
   private static final String зl = null;
   private static final String зо = null;
   private static final String зЪ = null;
   private static final String зй = null;
   private static final String зЯ = null;
   private static final String зЦ = null;
   private static final String з4 = null;
   private static final String зя = null;
   private static final String з5 = null;
   private static final String зэ = null;
   private static final String з2 = null;
   private static final String з6 = null;
   private static final String з8 = null;
   private static final String зю = null;
   private static final String зм = null;
   private static final String зь = null;
   private static final String зи = null;
   private static final String зе = null;
   private static final String зМ = null;
   private static final String зч = null;
   private static final String зп = null;
   private static final String зЫ = null;
   private static final String з诶 = null;
   private static final String зБ = null;
   private static final String з西 = null;
   private static final String зК = null;
   private static final String з弟 = null;
   private static final String зО = null;
   private static final String зВ = null;
   private static final String зЬ = null;
   private static final String зУ = null;
   private static final String зб = null;
   private static final String зС = null;
   private static final String зд = null;
   private static final String зИ = null;
   private static final String з9 = null;
   private static final String зк = null;
   private static final String з3 = null;
   private static final String з衣 = null;
   private static final String зХ = null;
   private static final String з1 = null;
   private static final String зн = null;
   private static final String з_ = null;
   private static final String з0 = null;
   private static final String зу = null;
   private static final String зI = null;
   private static final String зы = null;
   private static final String зш = null;
   private static final String зц = null;
   private static final String рЕ = null;
   private static final String рЗ = null;
   private static final String рН = null;
   private static final String рЩ = null;
   private static final String ра = null;
   private static final String рс = null;
   private static final String рх = null;
   private static final String р必 = null;
   private static final String рП = null;
   private static final String рф = null;
   private static final String рл = null;
   private static final String рД = null;
   private static final String рШ = null;
   private static final String рР = null;
   private static final String рз = null;
   private static final String рр = null;
   private static final String рГ = null;
   private static final String рт = null;
   private static final String рА = null;
   private static final String рг = null;
   private static final String рЖ = null;
   private static final String рЭ = null;
   private static final String рЙ = null;
   private static final String рФ = null;
   private static final String рЮ = null;
   private static final String ръ = null;
   private static final String рЛ = null;
   private static final String рO = null;
   private static final String рТ = null;
   private static final String рЧ = null;
   private static final String рв = null;
   private static final String рж = null;
   private static final String рщ = null;
   private static final String р7 = null;
   private static final String рl = null;
   private static final String ро = null;
   private static final String рЪ = null;
   private static final String рй = null;
   private static final String рЯ = null;
   private static final String рЦ = null;
   private static final String р4 = null;
   private static final String ря = null;
   private static final String р5 = null;
   private static final String рэ = null;
   private static final String р2 = null;
   private static final String р6 = null;
   private static final String р8 = null;
   private static final String рю = null;
   private static final String рм = null;
   private static final String рь = null;
   private static final String ри = null;
   private static final String ре = null;
   private static final String рМ = null;
   private static final String рч = null;
   private static final String рп = null;
   private static final String рЫ = null;
   private static final String р诶 = null;
   private static final String рБ = null;
   private static final String р西 = null;
   private static final String рК = null;
   private static final String р弟 = null;
   private static final String рО = null;
   private static final String рВ = null;
   private static final String рЬ = null;
   private static final String рУ = null;
   private static final String рб = null;
   private static final String рС = null;
   private static final String рд = null;
   private static final String рИ = null;
   private static final String р9 = null;
   private static final String рк = null;
   private static final String р3 = null;
   private static final String р衣 = null;
   private static final String рХ = null;
   private static final String р1 = null;
   private static final String рн = null;
   private static final String р_ = null;
   private static final String р0 = null;
   private static final String ру = null;
   private static final String рI = null;
   private static final String ры = null;
   private static final String рш = null;
   private static final String рц = null;
   private static final String ГЕ = null;
   private static final String ГЗ = null;
   private static final String ГН = null;
   private static final String ГЩ = null;
   private static final String Га = null;
   private static final String Гс = null;
   private static final String Гх = null;
   private static final String Г必 = null;
   private static final String ГП = null;
   private static final String Гф = null;
   private static final String Гл = null;
   private static final String ГД = null;
   private static final String ГШ = null;
   private static final String ГР = null;
   private static final String Гз = null;
   private static final String Гр = null;
   private static final String ГГ = null;
   private static final String Гт = null;
   private static final String ГА = null;
   private static final String Гг = null;
   private static final String ГЖ = null;
   private static final String ГЭ = null;
   private static final String ГЙ = null;
   private static final String ГФ = null;
   private static final String ГЮ = null;
   private static final String Гъ = null;
   private static final String ГЛ = null;
   private static final String ГO = null;
   private static final String ГТ = null;
   private static final String ГЧ = null;
   private static final String Гв = null;
   private static final String Гж = null;
   private static final String Гщ = null;
   private static final String Г7 = null;
   private static final String Гl = null;
   private static final String Го = null;
   private static final String ГЪ = null;
   private static final String Гй = null;
   private static final String ГЯ = null;
   private static final String ГЦ = null;
   private static final String Г4 = null;
   private static final String Гя = null;
   private static final String Г5 = null;
   private static final String Гэ = null;
   private static final String Г2 = null;
   private static final String Г6 = null;
   private static final String Г8 = null;
   private static final String Гю = null;
   private static final String Гм = null;
   private static final String Гь = null;
   private static final String Ги = null;
   private static final String Ге = null;
   private static final String ГМ = null;
   private static final String Гч = null;
   private static final String Гп = null;
   private static final String ГЫ = null;
   private static final String Г诶 = null;
   private static final String ГБ = null;
   private static final String Г西 = null;
   private static final String ГК = null;
   private static final String Г弟 = null;
   private static final String ГО = null;
   private static final String ГВ = null;
   private static final String ГЬ = null;
   private static final String ГУ = null;
   private static final String Гб = null;
   private static final String ГС = null;
   private static final String Гд = null;
   private static final String ГИ = null;
   private static final String Г9 = null;
   private static final String Гк = null;
   private static final String Г3 = null;
   private static final String Г衣 = null;
   private static final String ГХ = null;
   private static final String Г1 = null;
   private static final String Гн = null;
   private static final String Г_ = null;
   private static final String Г0 = null;
   private static final String Гу = null;
   private static final String ГI = null;
   private static final String Гы = null;
   private static final String Гш = null;
   private static final String Гц = null;
   private static final String тЕ = null;
   private static final String тЗ = null;
   private static final String тН = null;
   private static final String тЩ = null;
   private static final String та = null;
   private static final String тс = null;
   private static final String тх = null;
   private static final String т必 = null;
   private static final String тП = null;
   private static final String тф = null;
   private static final String тл = null;
   private static final String тД = null;
   private static final String тШ = null;
   private static final String тР = null;
   private static final String тз = null;
   private static final String тр = null;
   private static final String тГ = null;
   private static final String тт = null;
   private static final String тА = null;
   private static final String тг = null;
   private static final String тЖ = null;
   private static final String тЭ = null;
   private static final String тЙ = null;
   private static final String тФ = null;
   private static final String тЮ = null;
   private static final String тъ = null;
   private static final String тЛ = null;
   private static final String тO = null;
   private static final String тТ = null;
   private static final String тЧ = null;
   private static final String тв = null;
   private static final String тж = null;
   private static final String тщ = null;
   private static final String т7 = null;
   private static final String тl = null;
   private static final String то = null;
   private static final String тЪ = null;
   private static final String тй = null;
   private static final String тЯ = null;
   private static final String тЦ = null;
   private static final String т4 = null;
   private static final String тя = null;
   private static final String т5 = null;
   private static final String тэ = null;
   private static final String т2 = null;
   private static final String т6 = null;
   private static final String т8 = null;
   private static final String тю = null;
   private static final String тм = null;
   private static final String ть = null;
   private static final String ти = null;
   private static final String те = null;
   private static final String тМ = null;
   private static final String тч = null;
   private static final String тп = null;
   private static final String тЫ = null;
   private static final String т诶 = null;
   private static final String тБ = null;
   private static final String т西 = null;
   private static final String тК = null;
   private static final String т弟 = null;
   private static final String тО = null;
   private static final String тВ = null;
   private static final String тЬ = null;
   private static final String тУ = null;
   private static final String тб = null;
   private static final String тС = null;
   private static final String тд = null;
   private static final String тИ = null;
   private static final String т9 = null;
   private static final String тк = null;
   private static final String т3 = null;
   private static final String т衣 = null;
   private static final String тХ = null;
   private static final String т1 = null;
   private static final String тн = null;
   private static final String т_ = null;
   private static final String т0 = null;
   private static final String ту = null;
   private static final String тI = null;
   private static final String ты = null;
   private static final String тш = null;
   private static final String тц = null;
   private static final String АЕ = null;
   private static final String АЗ = null;
   private static final String АН = null;
   private static final String АЩ = null;
   private static final String Аа = null;
   private static final String Ас = null;
   private static final String Ах = null;
   private static final String А必 = null;
   private static final String АП = null;
   private static final String Аф = null;
   private static final String Ал = null;
   private static final String АД = null;
   private static final String АШ = null;
   private static final String АР = null;
   private static final String Аз = null;
   private static final String Ар = null;
   private static final String АГ = null;
   private static final String Ат = null;
   private static final String АА = null;
   private static final String Аг = null;
   private static final String АЖ = null;
   private static final String АЭ = null;
   private static final String АЙ = null;
   private static final String АФ = null;
   private static final String АЮ = null;
   private static final String Аъ = null;
   private static final String АЛ = null;
   private static final String АO = null;
   private static final String АТ = null;
   private static final String АЧ = null;
   private static final String Ав = null;
   private static final String Аж = null;
   private static final String Ащ = null;
   private static final String А7 = null;
   private static final String Аl = null;
   private static final String Ао = null;
   private static final String АЪ = null;
   private static final String Ай = null;
   private static final String АЯ = null;
   private static final String АЦ = null;
   private static final String А4 = null;
   private static final String Ая = null;
   private static final String А5 = null;
   private static final String Аэ = null;
   private static final String А2 = null;
   private static final String А6 = null;
   private static final String А8 = null;
   private static final String Аю = null;
   private static final String Ам = null;
   private static final String Аь = null;
   private static final String Аи = null;
   private static final String Ае = null;
   private static final String АМ = null;
   private static final String Ач = null;
   private static final String Ап = null;
   private static final String АЫ = null;
   private static final String А诶 = null;
   private static final String АБ = null;
   private static final String А西 = null;
   private static final String АК = null;
   private static final String А弟 = null;
   private static final String АО = null;
   private static final String АВ = null;
   private static final String АЬ = null;
   private static final String АУ = null;
   private static final String Аб = null;
   private static final String АС = null;
   private static final String Ад = null;
   private static final String АИ = null;
   private static final String А9 = null;
   private static final String Ак = null;
   private static final String А3 = null;
   private static final String А衣 = null;
   private static final String АХ = null;
   private static final String А1 = null;
   private static final String Ан = null;
   private static final String А_ = null;
   private static final String А0 = null;
   private static final String Ау = null;
   private static final String АI = null;
   private static final String Аы = null;
   private static final String Аш = null;
   private static final String Ац = null;
   private static final String гЕ = null;
   private static final String гЗ = null;
   private static final String гН = null;
   private static final String гЩ = null;
   private static final String га = null;
   private static final String гс = null;
   private static final String гх = null;
   private static final String г必 = null;
   private static final String гП = null;
   private static final String гф = null;
   private static final String гл = null;
   private static final String гД = null;
   private static final String гШ = null;
   private static final String гР = null;
   private static final String гз = null;
   private static final String гр = null;
   private static final String гГ = null;
   private static final String гт = null;
   private static final String гА = null;
   private static final String гг = null;
   private static final String гЖ = null;
   private static final String гЭ = null;
   private static final String гЙ = null;
   private static final String гФ = null;
   private static final String гЮ = null;
   private static final String гъ = null;
   private static final String гЛ = null;
   private static final String гO = null;
   private static final String гТ = null;
   private static final String гЧ = null;
   private static final String гв = null;
   private static final String гж = null;
   private static final String гщ = null;
   private static final String г7 = null;
   private static final String гl = null;
   private static final String го = null;
   private static final String гЪ = null;
   private static final String гй = null;
   private static final String гЯ = null;
   private static final String гЦ = null;
   private static final String г4 = null;
   private static final String гя = null;
   private static final String г5 = null;
   private static final String гэ = null;
   private static final String г2 = null;
   private static final String г6 = null;
   private static final String г8 = null;
   private static final String гю = null;
   private static final String гм = null;
   private static final String гь = null;
   private static final String ги = null;
   private static final String ге = null;
   private static final String гМ = null;
   private static final String гч = null;
   private static final String гп = null;
   private static final String гЫ = null;
   private static final String г诶 = null;
   private static final String гБ = null;
   private static final String г西 = null;
   private static final String гК = null;
   private static final String г弟 = null;
   private static final String гО = null;
   private static final String гВ = null;
   private static final String гЬ = null;
   private static final String гУ = null;
   private static final String гб = null;
   private static final String гС = null;
   private static final String гд = null;
   private static final String гИ = null;
   private static final String г9 = null;
   private static final String гк = null;
   private static final String г3 = null;
   private static final String г衣 = null;
   private static final String гХ = null;
   private static final String г1 = null;
   private static final String гн = null;
   private static final String г_ = null;
   private static final String г0 = null;
   private static final String гу = null;
   private static final String гI = null;
   private static final String 西п = new String("textures/entity/");
   private static final String 西Ы = new String(".png");
   private static final String 西诶 = new String("This is a utility class and cannot be instantiated");
   private static final String 西Б = new String("allay/allay 1 1");
   private static final String 西西 = new String("armadillo/armadillo 1 1");
   private static final String 西К = new String("armadillo/armadillo_baby 1 1");
   private static final String 西弟 = new String("armorstand/armorstand 1 1");
   private static final String 西О = new String("axolotl/axolotl_blue 1 1");
   private static final String 西В = new String("axolotl/axolotl_blue_baby 1 1");
   private static final String 西Ь = new String("axolotl/axolotl_cyan 1 1");
   private static final String 西У = new String("axolotl/axolotl_cyan_baby 1 1");
   private static final String 西б = new String("axolotl/axolotl_gold 1 1");
   private static final String 西С = new String("axolotl/axolotl_gold_baby 1 1");
   private static final String 西д = new String("axolotl/axolotl_lucy 1 1");
   private static final String 西И = new String("axolotl/axolotl_lucy_baby 1 1");
   private static final String 西9 = new String("axolotl/axolotl_wild 1 1");
   private static final String 西к = new String("axolotl/axolotl_wild_baby 1 1");
   private static final String 西3 = new String("banner/banner_base 1 1");
   private static final String 西衣 = new String("banner/base 1 1");
   private static final String 西Х = new String("banner/border 1 1");
   private static final String 西1 = new String("banner/bricks 1 1");
   private static final String 西н = new String("banner/circle 1 1");
   private static final String 西_ = new String("banner/creeper 1 1");
   private static final String 西0 = new String("banner/cross 1 1");
   private static final String 西у = new String("banner/curly_border 1 1");
   private static final String 西I = new String("banner/diagonal_left 1 1");
   private static final String 西ы = new String("banner/diagonal_right 1 1");
   private static final String 西ш = new String("banner/diagonal_up_left 1 1");
   private static final String 西ц = new String("banner/diagonal_up_right 1 1");
   private static final String КЕ = new String("banner/flow 1 1");
   private static final String КЗ = new String("banner/flower 1 1");
   private static final String КН = new String("banner/globe 1 1");
   private static final String КЩ = new String("banner/gradient 1 1");
   private static final String Ка = new String("banner/gradient_up 1 1");
   private static final String Кс = new String("banner/guster 1 1");
   private static final String Кх = new String("banner/half_horizontal 1 1");
   private static final String К必 = new String("banner/half_horizontal_bottom 1 1");
   private static final String КП = new String("banner/half_vertical 1 1");
   private static final String Кф = new String("banner/half_vertical_right 1 1");
   private static final String Кл = new String("banner/mojang 1 1");
   private static final String КД = new String("banner/piglin 1 1");
   private static final String КШ = new String("banner/rhombus 1 1");
   private static final String КР = new String("banner/skull 1 1");
   private static final String Кз = new String("banner/small_stripes 1 1");
   private static final String Кр = new String("banner/square_bottom_left 1 1");
   private static final String КГ = new String("banner/square_bottom_right 1 1");
   private static final String Кт = new String("banner/square_top_left 1 1");
   private static final String КА = new String("banner/square_top_right 1 1");
   private static final String Кг = new String("banner/straight_cross 1 1");
   private static final String КЖ = new String("banner/stripe_bottom 1 1");
   private static final String КЭ = new String("banner/stripe_center 1 1");
   private static final String КЙ = new String("banner/stripe_downleft 1 1");
   private static final String КФ = new String("banner/stripe_downright 1 1");
   private static final String КЮ = new String("banner/stripe_left 1 1");
   private static final String Къ = new String("banner/stripe_middle 1 1");
   private static final String КЛ = new String("banner/stripe_right 1 1");
   private static final String КO = new String("banner/stripe_top 1 1");
   private static final String КТ = new String("banner/triangle_bottom 1 1");
   private static final String КЧ = new String("banner/triangle_top 1 1");
   private static final String Кв = new String("banner/triangles_bottom 1 1");
   private static final String Кж = new String("banner/triangles_top 1 1");
   private static final String Кщ = new String("bat/bat 1 1");
   private static final String К7 = new String("beacon/beacon_beam 1 1");
   private static final String Кl = new String("bear/polarbear 2 1");
   private static final String Ко = new String("bear/polarbear_baby 1 1");
   private static final String КЪ = new String("bee/bee 1 1");
   private static final String Кй = new String("bee/bee_angry 1 1");
   private static final String КЯ = new String("bee/bee_angry_baby 1 1");
   private static final String КЦ = new String("bee/bee_angry_nectar 1 1");
   private static final String К4 = new String("bee/bee_angry_nectar_baby 1 1");
   private static final String Кя = new String("bee/bee_baby 1 1");
   private static final String К5 = new String("bee/bee_nectar 1 1");
   private static final String Кэ = new String("bee/bee_nectar_baby 1 1");
   private static final String К2 = new String("bee/bee_stinger 1 1");
   private static final String К6 = new String("bell/bell_body 1 1");
   private static final String К8 = new String("blaze/blaze 2 1");
   private static final String Кю = new String("boat/acacia 2 1");
   private static final String Км = new String("boat/bamboo 2 1");
   private static final String Кь = new String("boat/birch 2 1");
   private static final String Ки = new String("boat/cherry 2 1");
   private static final String Ке = new String("boat/dark_oak 2 1");
   private static final String КМ = new String("boat/jungle 2 1");
   private static final String Кч = new String("boat/mangrove 2 1");
   private static final String Кп = new String("boat/oak 2 1");
   private static final String КЫ = new String("boat/pale_oak 2 1");
   private static final String К诶 = new String("boat/spruce 2 1");
   private static final String КБ = new String("breeze/breeze 1 1");
   private static final String К西 = new String("breeze/breeze_eyes 1 1");
   private static final String КК = new String("breeze/breeze_wind 1 1");
   private static final String К弟 = new String("camel/camel 1 1");
   private static final String КО = new String("camel/camel_baby 1 1");
   private static final String КВ = new String("camel/camel_husk 1 1");
   private static final String КЬ = new String("cat/cat_all_black 2 1");
   private static final String КУ = new String("cat/cat_all_black_baby 1 1");
   private static final String Кб = new String("cat/cat_black 2 1");
   private static final String КС = new String("cat/cat_black_baby 1 1");
   private static final String Кд = new String("cat/cat_british_shorthair 2 1");
   private static final String КИ = new String("cat/cat_british_shorthair_baby 1 1");
   private static final String К9 = new String("cat/cat_calico 2 1");
   private static final String Кк = new String("cat/cat_calico_baby 1 1");
   private static final String К3 = new String("cat/cat_collar 2 1");
   private static final String К衣 = new String("cat/cat_collar_baby 1 1");
   private static final String КХ = new String("cat/cat_jellie 2 1");
   private static final String К1 = new String("cat/cat_jellie_baby 1 1");
   private static final String Кн = new String("cat/cat_persian 2 1");
   private static final String К_ = new String("cat/cat_persian_baby 1 1");
   private static final String К0 = new String("cat/cat_ragdoll 2 1");
   private static final String Ку = new String("cat/cat_ragdoll_baby 1 1");
   private static final String КI = new String("cat/cat_red 2 1");
   private static final String Кы = new String("cat/cat_red_baby 1 1");
   private static final String Кш = new String("cat/cat_siamese 2 1");
   private static final String Кц = new String("cat/cat_siamese_baby 1 1");
   private static final String 弟Е = new String("cat/cat_tabby 2 1");
   private static final String 弟З = new String("cat/cat_tabby_baby 1 1");
   private static final String 弟Н = new String("cat/cat_white 2 1");
   private static final String 弟Щ = new String("cat/cat_white_baby 1 1");
   private static final String 弟а = new String("cat/ocelot 2 1");
   private static final String 弟с = new String("cat/ocelot_baby 1 1");
   private static final String 弟х = new String("chest/christmas 1 1");
   private static final String 弟必 = new String("chest/christmas_left 1 1");
   private static final String 弟П = new String("chest/christmas_right 1 1");
   private static final String 弟ф = new String("chest/copper 1 1");
   private static final String 弟л = new String("chest/copper_exposed 1 1");
   private static final String 弟Д = new String("chest/copper_exposed_left 1 1");
   private static final String 弟Ш = new String("chest/copper_exposed_right 1 1");
   private static final String 弟Р = new String("chest/copper_left 1 1");
   private static final String 弟з = new String("chest/copper_oxidized 1 1");
   private static final String 弟р = new String("chest/copper_oxidized_left 1 1");
   private static final String 弟Г = new String("chest/copper_oxidized_right 1 1");
   private static final String 弟т = new String("chest/copper_right 1 1");
   private static final String 弟А = new String("chest/copper_weathered 1 1");
   private static final String 弟г = new String("chest/copper_weathered_left 1 1");
   private static final String 弟Ж = new String("chest/copper_weathered_right 1 1");
   private static final String 弟Э = new String("chest/ender 1 1");
   private static final String 弟Й = new String("chest/normal 1 1");
   private static final String 弟Ф = new String("chest/normal_left 1 1");
   private static final String 弟Ю = new String("chest/normal_right 1 1");
   private static final String 弟ъ = new String("chest/trapped 1 1");
   private static final String 弟Л = new String("chest/trapped_left 1 1");
   private static final String 弟O = new String("chest/trapped_right 1 1");
   private static final String 弟Т = new String("chest_boat/acacia 1 1");
   private static final String 弟Ч = new String("chest_boat/bamboo 1 1");
   private static final String 弟в = new String("chest_boat/birch 1 1");
   private static final String 弟ж = new String("chest_boat/cherry 1 1");
   private static final String 弟щ = new String("chest_boat/dark_oak 1 1");
   private static final String 弟7 = new String("chest_boat/jungle 1 1");
   private static final String 弟l = new String("chest_boat/mangrove 1 1");
   private static final String 弟о = new String("chest_boat/oak 1 1");
   private static final String 弟Ъ = new String("chest_boat/pale_oak 1 1");
   private static final String 弟й = new String("chest_boat/spruce 1 1");
   private static final String 弟Я = new String("chicken/chicken_cold 2 1");
   private static final String 弟Ц = new String("chicken/chicken_cold_baby 1 1");
   private static final String 弟4 = new String("chicken/chicken_temperate 2 1");
   private static final String 弟я = new String("chicken/chicken_temperate_baby 1 1");
   private static final String 弟5 = new String("chicken/chicken_warm 2 1");
   private static final String 弟э = new String("chicken/chicken_warm_baby 1 1");
   private static final String 弟2 = new String("conduit/base 2 1");
   private static final String 弟6 = new String("conduit/break_particle 1 1");
   private static final String 弟8 = new String("conduit/cage 2 1");
   private static final String 弟ю = new String("conduit/closed_eye 1 1");
   private static final String 弟м = new String("conduit/open_eye 1 1");
   private static final String 弟ь = new String("conduit/wind 1 11");
   private static final String 弟и = new String("conduit/wind_vertical 1 11");
   private static final String 弟е = new String("copper_golem/copper_golem 1 1");
   private static final String 弟М = new String("copper_golem/copper_golem_exposed 1 1");
   private static final String 弟ч = new String("copper_golem/copper_golem_eyes 1 1");
   private static final String 弟п = new String("copper_golem/copper_golem_eyes_exposed 1 1");
   private static final String 弟Ы = new String("copper_golem/copper_golem_eyes_oxidized 1 1");
   private static final String 弟诶 = new String("copper_golem/copper_golem_eyes_weathered 1 1");
   private static final String 弟Б = new String("copper_golem/copper_golem_oxidized 1 1");
   private static final String 弟西 = new String("copper_golem/copper_golem_weathered 1 1");
   private static final String 弟К = new String("cow/cow_cold 1 1");
   private static final String 弟弟 = new String("cow/cow_cold_baby 1 1");
   private static final String 弟О = new String("cow/cow_temperate 1 1");
   private static final String 弟В = new String("cow/cow_temperate_baby 1 1");
   private static final String 弟Ь = new String("cow/cow_warm 1 1");
   private static final String 弟У = new String("cow/cow_warm_baby 1 1");
   private static final String 弟б = new String("cow/mooshroom_brown 1 1");
   private static final String 弟С = new String("cow/mooshroom_brown_baby 1 1");
   private static final String 弟д = new String("cow/mooshroom_red 1 1");
   private static final String 弟И = new String("cow/mooshroom_red_baby 1 1");
   private static final String 弟9 = new String("creaking/creaking 1 1");
   private static final String 弟к = new String("creaking/creaking_eyes 1 1");
   private static final String 弟3 = new String("creeper/creeper 2 1");
   private static final String 弟衣 = new String("creeper/creeper_armor 2 1");
   private static final String 弟Х = new String("decorated_pot/angler_pottery_pattern 1 1");
   private static final String 弟1 = new String("decorated_pot/archer_pottery_pattern 1 1");
   private static final String 弟н = new String("decorated_pot/arms_up_pottery_pattern 1 1");
   private static final String 弟_ = new String("decorated_pot/blade_pottery_pattern 1 1");
   private static final String 弟0 = new String("decorated_pot/brewer_pottery_pattern 1 1");
   private static final String 弟у = new String("decorated_pot/burn_pottery_pattern 1 1");
   private static final String 弟I = new String("decorated_pot/danger_pottery_pattern 1 1");
   private static final String 弟ы = new String("decorated_pot/decorated_pot_base 1 1");
   private static final String 弟ш = new String("decorated_pot/decorated_pot_side 1 1");
   private static final String 弟ц = new String("decorated_pot/explorer_pottery_pattern 1 1");
   private static final String ОЕ = new String("decorated_pot/flow_pottery_pattern 1 1");
   private static final String ОЗ = new String("decorated_pot/friend_pottery_pattern 1 1");
   private static final String ОН = new String("decorated_pot/guster_pottery_pattern 1 1");
   private static final String ОЩ = new String("decorated_pot/heart_pottery_pattern 1 1");
   private static final String Оа = new String("decorated_pot/heartbreak_pottery_pattern 1 1");
   private static final String Ос = new String("decorated_pot/howl_pottery_pattern 1 1");
   private static final String Ох = new String("decorated_pot/miner_pottery_pattern 1 1");
   private static final String О必 = new String("decorated_pot/mourner_pottery_pattern 1 1");
   private static final String ОП = new String("decorated_pot/plenty_pottery_pattern 1 1");
   private static final String Оф = new String("decorated_pot/prize_pottery_pattern 1 1");
   private static final String Ол = new String("decorated_pot/scrape_pottery_pattern 1 1");
   private static final String ОД = new String("decorated_pot/sheaf_pottery_pattern 1 1");
   private static final String ОШ = new String("decorated_pot/shelter_pottery_pattern 1 1");
   private static final String ОР = new String("decorated_pot/skull_pottery_pattern 1 1");
   private static final String Оз = new String("decorated_pot/snort_pottery_pattern 1 1");
   private static final String Ор = new String("dolphin/dolphin 1 1");
   private static final String ОГ = new String("dolphin/dolphin_baby 1 1");
   private static final String От = new String("enchantment/enchanting_table_book 2 1");
   private static final String ОА = new String("end_crystal/end_crystal 2 1");
   private static final String Ог = new String("end_crystal/end_crystal_beam 1 16");
   private static final String ОЖ = new String("end_portal/end_gateway_beam 1 1");
   private static final String ОЭ = new String("end_portal/end_portal 1 1");
   private static final String ОЙ = new String("enderdragon/dragon 1 1");
   private static final String ОФ = new String("enderdragon/dragon_exploding 1 1");
   private static final String ОЮ = new String("enderdragon/dragon_eyes 1 1");
   private static final String Оъ = new String("enderdragon/dragon_fireball 1 1");
   private static final String ОЛ = new String("enderman/enderman 2 1");
   private static final String ОO = new String("enderman/enderman_eyes 2 1");
   private static final String ОТ = new String("endermite/endermite 2 1");
   private static final String ОЧ = new String("equipment/camel_husk_saddle/saddle 1 1");
   private static final String Ов = new String("equipment/camel_saddle/saddle 1 1");
   private static final String Ож = new String("equipment/donkey_saddle/saddle 1 1");
   private static final String Ощ = new String("equipment/happy_ghast_body/black_harness 1 1");
   private static final String О7 = new String("equipment/happy_ghast_body/blue_harness 1 1");
   private static final String Оl = new String("equipment/happy_ghast_body/brown_harness 1 1");
   private static final String Оо = new String("equipment/happy_ghast_body/cyan_harness 1 1");
   private static final String ОЪ = new String("equipment/happy_ghast_body/gray_harness 1 1");
   private static final String Ой = new String("equipment/happy_ghast_body/green_harness 1 1");
   private static final String ОЯ = new String("equipment/happy_ghast_body/light_blue_harness 1 1");
   private static final String ОЦ = new String("equipment/happy_ghast_body/light_gray_harness 1 1");
   private static final String О4 = new String("equipment/happy_ghast_body/lime_harness 1 1");
   private static final String Оя = new String("equipment/happy_ghast_body/magenta_harness 1 1");
   private static final String О5 = new String("equipment/happy_ghast_body/orange_harness 1 1");
   private static final String Оэ = new String("equipment/happy_ghast_body/pink_harness 1 1");
   private static final String О2 = new String("equipment/happy_ghast_body/purple_harness 1 1");
   private static final String О6 = new String("equipment/happy_ghast_body/red_harness 1 1");
   private static final String О8 = new String("equipment/happy_ghast_body/white_harness 1 1");
   private static final String Ою = new String("equipment/happy_ghast_body/yellow_harness 1 1");
   private static final String Ом = new String("equipment/horse_body/copper 1 1");
   private static final String Оь = new String("equipment/horse_body/diamond 1 1");
   private static final String Ои = new String("equipment/horse_body/gold 1 1");
   private static final String Ое = new String("equipment/horse_body/iron 1 1");
   private static final String ОМ = new String("equipment/horse_body/leather 1 1");
   private static final String Оч = new String("equipment/horse_body/leather_overlay 1 1");
   private static final String Оп = new String("equipment/horse_body/netherite 1 1");
   private static final String ОЫ = new String("equipment/horse_saddle/saddle 1 1");
   private static final String О诶 = new String("equipment/humanoid/chainmail 2 1");
   private static final String ОБ = new String("equipment/humanoid/copper 2 1");
   private static final String О西 = new String("equipment/humanoid/diamond 2 1");
   private static final String ОК = new String("equipment/humanoid/gold 2 1");
   private static final String О弟 = new String("equipment/humanoid/iron 2 1");
   private static final String ОО = new String("equipment/humanoid/leather 2 1");
   private static final String ОВ = new String("equipment/humanoid/leather_overlay 2 1");
   private static final String ОЬ = new String("equipment/humanoid/netherite 2 1");
   private static final String ОУ = new String("equipment/humanoid/turtle_scute 2 1");
   private static final String Об = new String("equipment/humanoid_baby/chainmail 1 1");
   private static final String ОС = new String("equipment/humanoid_baby/copper 1 1");
   private static final String Од = new String("equipment/humanoid_baby/diamond 1 1");
   private static final String ОИ = new String("equipment/humanoid_baby/gold 1 1");
   private static final String О9 = new String("equipment/humanoid_baby/iron 1 1");
   private static final String Ок = new String("equipment/humanoid_baby/leather 1 1");
   private static final String О3 = new String("equipment/humanoid_baby/leather_overlay 1 1");
   private static final String О衣 = new String("equipment/humanoid_baby/netherite 1 1");
   private static final String ОХ = new String("equipment/humanoid_baby/turtle_scute 1 1");
   private static final String О1 = new String("equipment/humanoid_leggings/chainmail 2 1");
   private static final String Он = new String("equipment/humanoid_leggings/copper 2 1");
   private static final String О_ = new String("equipment/humanoid_leggings/diamond 2 1");
   private static final String О0 = new String("equipment/humanoid_leggings/gold 2 1");
   private static final String Оу = new String("equipment/humanoid_leggings/iron 2 1");
   private static final String ОI = new String("equipment/humanoid_leggings/leather 2 1");
   private static final String Оы = new String("equipment/humanoid_leggings/leather_overlay 2 1");
   private static final String Ош = new String("equipment/humanoid_leggings/netherite 2 1");
   private static final String Оц = new String("equipment/llama_body/black 2 1");
   private static final String ВЕ = new String("equipment/llama_body/blue 2 1");
   private static final String ВЗ = new String("equipment/llama_body/brown 2 1");
   private static final String ВН = new String("equipment/llama_body/cyan 2 1");
   private static final String ВЩ = new String("equipment/llama_body/gray 2 1");
   private static final String Ва = new String("equipment/llama_body/green 2 1");
   private static final String Вс = new String("equipment/llama_body/light_blue 2 1");
   private static final String Вх = new String("equipment/llama_body/light_gray 2 1");
   private static final String В必 = new String("equipment/llama_body/lime 2 1");
   private static final String ВП = new String("equipment/llama_body/magenta 2 1");
   private static final String Вф = new String("equipment/llama_body/orange 2 1");
   private static final String Вл = new String("equipment/llama_body/pink 2 1");
   private static final String ВД = new String("equipment/llama_body/purple 2 1");
   private static final String ВШ = new String("equipment/llama_body/red 2 1");
   private static final String ВР = new String("equipment/llama_body/trader_llama 2 1");
   private static final String Вз = new String("equipment/llama_body/trader_llama_baby 1 1");
   private static final String Вр = new String("equipment/llama_body/white 2 1");
   private static final String ВГ = new String("equipment/llama_body/yellow 2 1");
   private static final String Вт = new String("equipment/mule_saddle/saddle 1 1");
   private static final String ВА = new String("equipment/nautilus_body/copper 1 1");
   private static final String Вг = new String("equipment/nautilus_body/diamond 1 1");
   private static final String ВЖ = new String("equipment/nautilus_body/gold 1 1");
   private static final String ВЭ = new String("equipment/nautilus_body/iron 1 1");
   private static final String ВЙ = new String("equipment/nautilus_body/netherite 1 1");
   private static final String ВФ = new String("equipment/nautilus_saddle/saddle 1 1");
   private static final String ВЮ = new String("equipment/pig_saddle/saddle 1 1");
   private static final String Въ = new String("equipment/skeleton_horse_saddle/saddle 1 1");
   private static final String ВЛ = new String("equipment/strider_saddle/saddle 1 2");
   private static final String ВO = new String("equipment/wings/elytra 2 1");
   private static final String ВТ = new String("equipment/wolf_body/armadillo_scute 2 1");
   private static final String ВЧ = new String("equipment/wolf_body/armadillo_scute_overlay 2 1");
   private static final String Вв = new String("equipment/zombie_horse_saddle/saddle 1 1");
   private static final String Вж = new String("experience/experience_orb 1 1");
   private static final String Вщ = new String("fish/cod 1 1");
   private static final String В7 = new String("fish/pufferfish 1 1");
   private static final String Вl = new String("fish/salmon 1 1");
   private static final String Во = new String("fish/tropical_a 1 1");
   private static final String ВЪ = new String("fish/tropical_a_pattern_1 1 1");
   private static final String Вй = new String("fish/tropical_a_pattern_2 1 1");
   private static final String ВЯ = new String("fish/tropical_a_pattern_3 1 1");
   private static final String ВЦ = new String("fish/tropical_a_pattern_4 1 1");
   private static final String В4 = new String("fish/tropical_a_pattern_5 1 1");
   private static final String Вя = new String("fish/tropical_a_pattern_6 1 1");
   private static final String В5 = new String("fish/tropical_b 1 1");
   private static final String Вэ = new String("fish/tropical_b_pattern_1 1 1");
   private static final String В2 = new String("fish/tropical_b_pattern_2 1 1");
   private static final String В6 = new String("fish/tropical_b_pattern_3 1 1");
   private static final String В8 = new String("fish/tropical_b_pattern_4 1 1");
   private static final String Вю = new String("fish/tropical_b_pattern_5 1 1");
   private static final String Вм = new String("fish/tropical_b_pattern_6 1 1");
   private static final String Вь = new String("fishing/fishing_hook 1 1");
   private static final String Ви = new String("fox/fox 3 2");
   private static final String Ве = new String("fox/fox_baby 1 1");
   private static final String ВМ = new String("fox/fox_sleep 3 2");
   private static final String Вч = new String("fox/fox_sleep_baby 1 1");
   private static final String Вп = new String("fox/fox_snow 3 2");
   private static final String ВЫ = new String("fox/fox_snow_baby 1 1");
   private static final String В诶 = new String("fox/fox_snow_sleep 3 2");
   private static final String ВБ = new String("fox/fox_snow_sleep_baby 1 1");
   private static final String В西 = new String("frog/frog_cold 1 1");
   private static final String ВК = new String("frog/frog_temperate 1 1");
   private static final String В弟 = new String("frog/frog_warm 1 1");
   private static final String ВО = new String("ghast/ghast 2 1");
   private static final String ВВ = new String("ghast/ghast_shooting 2 1");
   private static final String ВЬ = new String("ghast/happy_ghast 1 1");
   private static final String ВУ = new String("ghast/happy_ghast_baby 1 1");
   private static final String Вб = new String("ghast/happy_ghast_ropes 1 1");
   private static final String ВС = new String("goat/goat 1 1");
   private static final String Вд = new String("goat/goat_baby 1 1");
   private static final String ВИ = new String("guardian/guardian 1 1");
   private static final String В9 = new String("guardian/guardian_beam 1 1");
   private static final String Вк = new String("guardian/guardian_elder 1 1");
   private static final String В3 = new String("hoglin/hoglin 2 1");
   private static final String В衣 = new String("hoglin/hoglin_baby 1 1");
   private static final String ВХ = new String("hoglin/zoglin 2 1");
   private static final String В1 = new String("hoglin/zoglin_baby 1 1");
   private static final String Вн = new String("horse/donkey 1 1");
   private static final String В_ = new String("horse/donkey_baby 1 1");
   private static final String В0 = new String("horse/horse_black 1 1");
   private static final String Ву = new String("horse/horse_black_baby 1 1");
   private static final String ВI = new String("horse/horse_brown 1 1");
   private static final String Вы = new String("horse/horse_brown_baby 1 1");
   private static final String Вш = new String("horse/horse_chestnut 1 1");
   private static final String Вц = new String("horse/horse_chestnut_baby 1 1");
   private static final String ЬЕ = new String("horse/horse_creamy 1 1");
   private static final String ЬЗ = new String("horse/horse_creamy_baby 1 1");
   private static final String ЬН = new String("horse/horse_darkbrown 1 1");
   private static final String ЬЩ = new String("horse/horse_darkbrown_baby 1 1");
   private static final String Ьа = new String("horse/horse_gray 1 1");
   private static final String Ьс = new String("horse/horse_gray_baby 1 1");
   private static final String Ьх = new String("horse/horse_markings_blackdots 1 1");
   private static final String Ь必 = new String("horse/horse_markings_blackdots_baby 1 1");
   private static final String ЬП = new String("horse/horse_markings_white 1 1");
   private static final String Ьф = new String("horse/horse_markings_white_baby 1 1");
   private static final String Ьл = new String("horse/horse_markings_whitedots 1 1");
   private static final String ЬД = new String("horse/horse_markings_whitedots_baby 1 1");
   private static final String ЬШ = new String("horse/horse_markings_whitefield 1 1");
   private static final String ЬР = new String("horse/horse_markings_whitefield_baby 1 1");
   private static final String Ьз = new String("horse/horse_skeleton 1 1");
   private static final String Ьр = new String("horse/horse_skeleton_baby 1 1");
   private static final String ЬГ = new String("horse/horse_white 1 1");
   private static final String Ьт = new String("horse/horse_white_baby 1 1");
   private static final String ЬА = new String("horse/horse_zombie 1 1");
   private static final String Ьг = new String("horse/horse_zombie_baby 1 1");
   private static final String ЬЖ = new String("horse/mule 1 1");
   private static final String ЬЭ = new String("horse/mule_baby 1 1");
   private static final String ЬЙ = new String("illager/evoker 1 1");
   private static final String ЬФ = new String("illager/evoker_fangs 2 1");
   private static final String ЬЮ = new String("illager/illusioner 1 1");
   private static final String Ьъ = new String("illager/pillager 1 1");
   private static final String ЬЛ = new String("illager/ravager 1 1");
   private static final String ЬO = new String("illager/vex 1 1");
   private static final String ЬТ = new String("illager/vex_charging 1 1");
   private static final String ЬЧ = new String("illager/vindicator 1 1");
   private static final String Ьв = new String("iron_golem/iron_golem 1 1");
   private static final String Ьж = new String("iron_golem/iron_golem_crackiness_high 1 1");
   private static final String Ьщ = new String("iron_golem/iron_golem_crackiness_low 1 1");
   private static final String Ь7 = new String("iron_golem/iron_golem_crackiness_medium 1 1");
   private static final String Ьl = new String("lead_knot/lead_knot 1 1");
   private static final String Ьо = new String("llama/llama_brown 2 1");
   private static final String ЬЪ = new String("llama/llama_brown_baby 1 1");
   private static final String Ьй = new String("llama/llama_creamy 2 1");
   private static final String ЬЯ = new String("llama/llama_creamy_baby 1 1");
   private static final String ЬЦ = new String("llama/llama_gray 2 1");
   private static final String Ь4 = new String("llama/llama_gray_baby 1 1");
   private static final String Ья = new String("llama/llama_spit 2 1");
   private static final String Ь5 = new String("llama/llama_white 2 1");
   private static final String Ьэ = new String("llama/llama_white_baby 1 1");
   private static final String Ь2 = new String("minecart/minecart 2 1");
   private static final String Ь6 = new String("nautilus/nautilus 1 1");
   private static final String Ь8 = new String("nautilus/nautilus_baby 1 1");
   private static final String Ью = new String("nautilus/zombie_nautilus 1 1");
   private static final String Ьм = new String("nautilus/zombie_nautilus_coral 1 1");
   private static final String Ьь = new String("panda/aggressive_panda_baby 1 1");
   private static final String Ьи = new String("panda/brown_panda_baby 1 1");
   private static final String Ье = new String("panda/lazy_panda_baby 1 1");
   private static final String ЬМ = new String("panda/panda 1 1");
   private static final String Ьч = new String("panda/panda_aggressive 1 1");
   private static final String Ьп = new String("panda/panda_baby 1 1");
   private static final String ЬЫ = new String("panda/panda_brown 1 1");
   private static final String Ь诶 = new String("panda/panda_lazy 1 1");
   private static final String ЬБ = new String("panda/panda_playful 1 1");
   private static final String Ь西 = new String("panda/panda_weak 1 1");
   private static final String ЬК = new String("panda/panda_worried 1 1");
   private static final String Ь弟 = new String("panda/playful_panda_baby 1 1");
   private static final String ЬО = new String("panda/weak_panda_baby 1 1");
   private static final String ЬВ = new String("panda/worried_panda_baby 1 1");
   private static final String ЬЬ = new String("parrot/parrot_blue 1 1");
   private static final String ЬУ = new String("parrot/parrot_green 1 1");
   private static final String Ьб = new String("parrot/parrot_grey 1 1");
   private static final String ЬС = new String("parrot/parrot_red_blue 1 1");
   private static final String Ьд = new String("parrot/parrot_yellow_blue 1 1");
   private static final String ЬИ = new String("phantom/phantom 1 1");
   private static final String Ь9 = new String("phantom/phantom_eyes 1 1");
   private static final String Ьк = new String("pig/pig_cold 1 1");
   private static final String Ь3 = new String("pig/pig_cold_baby 1 1");
   private static final String Ь衣 = new String("pig/pig_temperate 1 1");
   private static final String ЬХ = new String("pig/pig_temperate_baby 1 1");
   private static final String Ь1 = new String("pig/pig_warm 1 1");
   private static final String Ьн = new String("pig/pig_warm_baby 1 1");
   private static final String Ь_ = new String("piglin/piglin 1 1");
   private static final String Ь0 = new String("piglin/piglin_baby 1 1");
   private static final String Ьу = new String("piglin/piglin_brute 1 1");
   private static final String ЬI = new String("piglin/zombified_piglin 1 1");
   private static final String Ьы = new String("piglin/zombified_piglin_baby 1 1");
   private static final String Ьш = new String("player/slim/alex 1 1");
   private static final String Ьц = new String("player/slim/ari 1 1");
   private static final String УЕ = new String("player/slim/efe 1 1");
   private static final String УЗ = new String("player/slim/kai 1 1");
   private static final String УН = new String("player/slim/makena 1 1");
   private static final String УЩ = new String("player/slim/noor 1 1");
   private static final String Уа = new String("player/slim/steve 1 1");
   private static final String Ус = new String("player/slim/sunny 1 1");
   private static final String Ух = new String("player/slim/zuri 1 1");
   private static final String У必 = new String("player/wide/alex 1 1");
   private static final String УП = new String("player/wide/ari 1 1");
   private static final String Уф = new String("player/wide/efe 1 1");
   private static final String Ул = new String("player/wide/kai 1 1");
   private static final String УД = new String("player/wide/makena 1 1");
   private static final String УШ = new String("player/wide/noor 1 1");
   private static final String УР = new String("player/wide/steve 1 1");
   private static final String Уз = new String("player/wide/sunny 1 1");
   private static final String Ур = new String("player/wide/zuri 1 1");
   private static final String УГ = new String("projectiles/arrow 1 1");
   private static final String Ут = new String("projectiles/arrow_spectral 1 1");
   private static final String УА = new String("projectiles/arrow_tipped 1 1");
   private static final String Уг = new String("projectiles/wind_charge 2 1");
   private static final String УЖ = new String("rabbit/rabbit_black 1 1");
   private static final String УЭ = new String("rabbit/rabbit_black_baby 1 1");
   private static final String УЙ = new String("rabbit/rabbit_brown 1 1");
   private static final String УФ = new String("rabbit/rabbit_brown_baby 1 1");
   private static final String УЮ = new String("rabbit/rabbit_caerbannog 1 1");
   private static final String Уъ = new String("rabbit/rabbit_caerbannog_baby 1 1");
   private static final String УЛ = new String("rabbit/rabbit_gold 1 1");
   private static final String УO = new String("rabbit/rabbit_gold_baby 1 1");
   private static final String УТ = new String("rabbit/rabbit_salt 1 1");
   private static final String УЧ = new String("rabbit/rabbit_salt_baby 1 1");
   private static final String Ув = new String("rabbit/rabbit_toast 1 1");
   private static final String Уж = new String("rabbit/rabbit_toast_baby 1 1");
   private static final String Ущ = new String("rabbit/rabbit_white 1 1");
   private static final String У7 = new String("rabbit/rabbit_white_baby 1 1");
   private static final String Уl = new String("rabbit/rabbit_white_splotched 1 1");
   private static final String Уо = new String("rabbit/rabbit_white_splotched_baby 1 1");
   private static final String УЪ = new String("sheep/sheep 2 1");
   private static final String Уй = new String("sheep/sheep_baby 2 1");
   private static final String УЯ = new String("sheep/sheep_wool 2 1");
   private static final String УЦ = new String("sheep/sheep_wool_baby 2 1");
   private static final String У4 = new String("sheep/sheep_wool_undercoat 2 1");
   private static final String Уя = new String("shield/base 1 1");
   private static final String У5 = new String("shield/border 1 1");
   private static final String Уэ = new String("shield/bricks 1 1");
   private static final String У2 = new String("shield/circle 1 1");
   private static final String У6 = new String("shield/creeper 1 1");
   private static final String У8 = new String("shield/cross 1 1");
   private static final String Ую = new String("shield/curly_border 1 1");
   private static final String Ум = new String("shield/diagonal_left 1 1");
   private static final String Уь = new String("shield/diagonal_right 1 1");
   private static final String Уи = new String("shield/diagonal_up_left 1 1");
   private static final String Уе = new String("shield/diagonal_up_right 1 1");
   private static final String УМ = new String("shield/flow 1 1");
   private static final String Уч = new String("shield/flower 1 1");
   private static final String Уп = new String("shield/globe 1 1");
   private static final String УЫ = new String("shield/gradient 1 1");
   private static final String У诶 = new String("shield/gradient_up 1 1");
   private static final String УБ = new String("shield/guster 1 1");
   private static final String У西 = new String("shield/half_horizontal 1 1");
   private static final String УК = new String("shield/half_horizontal_bottom 1 1");
   private static final String У弟 = new String("shield/half_vertical 1 1");
   private static final String УО = new String("shield/half_vertical_right 1 1");
   private static final String УВ = new String("shield/mojang 1 1");
   private static final String УЬ = new String("shield/piglin 1 1");
   private static final String УУ = new String("shield/rhombus 1 1");
   private static final String Уб = new String("shield/shield_base 1 1");
   private static final String УС = new String("shield/shield_base_nopattern 1 1");
   private static final String Уд = new String("shield/skull 1 1");
   private static final String УИ = new String("shield/small_stripes 1 1");
   private static final String У9 = new String("shield/square_bottom_left 1 1");
   private static final String Ук = new String("shield/square_bottom_right 1 1");
   private static final String У3 = new String("shield/square_top_left 1 1");
   private static final String У衣 = new String("shield/square_top_right 1 1");
   private static final String УХ = new String("shield/straight_cross 1 1");
   private static final String У1 = new String("shield/stripe_bottom 1 1");
   private static final String Ун = new String("shield/stripe_center 1 1");
   private static final String У_ = new String("shield/stripe_downleft 1 1");
   private static final String У0 = new String("shield/stripe_downright 1 1");
   private static final String Уу = new String("shield/stripe_left 1 1");
   private static final String УI = new String("shield/stripe_middle 1 1");
   private static final String Уы = new String("shield/stripe_right 1 1");
   private static final String Уш = new String("shield/stripe_top 1 1");
   private static final String Уц = new String("shield/triangle_bottom 1 1");
   private static final String бЕ = new String("shield/triangle_top 1 1");
   private static final String бЗ = new String("shield/triangles_bottom 1 1");
   private static final String бН = new String("shield/triangles_top 1 1");
   private static final String бЩ = new String("shulker/shulker 1 1");
   private static final String ба = new String("shulker/shulker_black 1 1");
   private static final String бс = new String("shulker/shulker_blue 1 1");
   private static final String бх = new String("shulker/shulker_brown 1 1");
   private static final String б必 = new String("shulker/shulker_cyan 1 1");
   private static final String бП = new String("shulker/shulker_gray 1 1");
   private static final String бф = new String("shulker/shulker_green 1 1");
   private static final String бл = new String("shulker/shulker_light_blue 1 1");
   private static final String бД = new String("shulker/shulker_light_gray 1 1");
   private static final String бШ = new String("shulker/shulker_lime 1 1");
   private static final String бР = new String("shulker/shulker_magenta 1 1");
   private static final String бз = new String("shulker/shulker_orange 1 1");
   private static final String бр = new String("shulker/shulker_pink 1 1");
   private static final String бГ = new String("shulker/shulker_purple 1 1");
   private static final String бт = new String("shulker/shulker_red 1 1");
   private static final String бА = new String("shulker/shulker_white 1 1");
   private static final String бг = new String("shulker/shulker_yellow 1 1");
   private static final String бЖ = new String("shulker/spark 2 1");
   private static final String бЭ = new String("silverfish/silverfish 2 1");
   private static final String бЙ = new String("skeleton/bogged 2 1");
   private static final String бФ = new String("skeleton/bogged_overlay 2 1");
   private static final String бЮ = new String("skeleton/parched 1 1");
   private static final String бъ = new String("skeleton/skeleton 2 1");
   private static final String бЛ = new String("skeleton/stray 2 1");
   private static final String бO = new String("skeleton/stray_overlay 2 1");
   private static final String бТ = new String("skeleton/wither_skeleton 2 1");
   private static final String бЧ = new String("slime/magmacube 1 1");
   private static final String бв = new String("slime/slime 2 1");
   private static final String бж = new String("sniffer/sniffer 1 1");
   private static final String бщ = new String("sniffer/snifflet 1 1");
   private static final String б7 = new String("snow_golem/snow_golem 1 1");
   private static final String бl = new String("spider/cave_spider 2 1");
   private static final String бо = new String("spider/spider 2 1");
   private static final String бЪ = new String("spider/spider_eyes 2 1");
   private static final String бй = new String("squid/glow_squid 2 1");
   private static final String бЯ = new String("squid/glow_squid_baby 1 1");
   private static final String бЦ = new String("squid/squid 2 1");
   private static final String б4 = new String("squid/squid_baby 1 1");
   private static final String бя = new String("strider/strider 1 2");
   private static final String б5 = new String("strider/strider_baby 1 1");
   private static final String бэ = new String("strider/strider_cold 1 2");
   private static final String б2 = new String("strider/strider_cold_baby 1 1");
   private static final String б6 = new String("sulfur_cube/sulfur_cube_inner 1 1");
   private static final String б8 = new String("sulfur_cube/sulfur_cube_inner_small 1 1");
   private static final String бю = new String("sulfur_cube/sulfur_cube_outer 1 1");
   private static final String бм = new String("sulfur_cube/sulfur_cube_outer_small 1 1");
   private static final String бь = new String("tadpole/tadpole 1 1");
   private static final String би = new String("trident/trident 1 1");
   private static final String бе = new String("trident/trident_riptide 1 1");
   private static final String бМ = new String("turtle/turtle 2 1");
   private static final String бч = new String("turtle/turtle_baby 1 1");
   private static final String бп = new String("villager/baby/desert 1 1");
   private static final String бЫ = new String("villager/baby/jungle 1 1");
   private static final String б诶 = new String("villager/baby/plains 1 1");
   private static final String бБ = new String("villager/baby/savanna 1 1");
   private static final String б西 = new String("villager/baby/snow 1 1");
   private static final String бК = new String("villager/baby/swamp 1 1");
   private static final String б弟 = new String("villager/baby/taiga 1 1");
   private static final String бО = new String("villager/profession/armorer 1 1");
   private static final String бВ = new String("villager/profession/butcher 1 1");
   private static final String бЬ = new String("villager/profession/cartographer 1 1");
   private static final String бУ = new String("villager/profession/cleric 1 1");
   private static final String бб = new String("villager/profession/farmer 1 1");
   private static final String бС = new String("villager/profession/fisherman 1 1");
   private static final String бд = new String("villager/profession/fletcher 1 1");
   private static final String бИ = new String("villager/profession/leatherworker 1 1");
   private static final String б9 = new String("villager/profession/librarian 1 1");
   private static final String бк = new String("villager/profession/mason 1 1");
   private static final String б3 = new String("villager/profession/nitwit 1 1");
   private static final String б衣 = new String("villager/profession/shepherd 1 1");
   private static final String бХ = new String("villager/profession/toolsmith 1 1");
   private static final String б1 = new String("villager/profession/weaponsmith 1 1");
   private static final String бн = new String("villager/profession_level/diamond 1 1");
   private static final String б_ = new String("villager/profession_level/emerald 1 1");
   private static final String б0 = new String("villager/profession_level/gold 1 1");
   private static final String бу = new String("villager/profession_level/iron 1 1");
   private static final String бI = new String("villager/profession_level/stone 1 1");
   private static final String бы = new String("villager/type/desert 1 1");
   private static final String бш = new String("villager/type/jungle 1 1");
   private static final String бц = new String("villager/type/plains 1 1");
   private static final String СЕ = new String("villager/type/savanna 1 1");
   private static final String СЗ = new String("villager/type/snow 1 1");
   private static final String СН = new String("villager/type/swamp 1 1");
   private static final String СЩ = new String("villager/type/taiga 1 1");
   private static final String Са = new String("villager/villager 1 1");
   private static final String Сс = new String("villager/villager_baby 1 1");
   private static final String Сх = new String("wandering_trader/wandering_trader 1 1");
   private static final String С必 = new String("warden/warden 1 1");
   private static final String СП = new String("warden/warden_bioluminescent_layer 1 1");
   private static final String Сф = new String("warden/warden_heart 1 1");
   private static final String Сл = new String("warden/warden_pulsating_spots_1 1 1");
   private static final String СД = new String("warden/warden_pulsating_spots_2 1 1");
   private static final String СШ = new String("witch/witch 1 2");
   private static final String СР = new String("wither/wither 1 1");
   private static final String Сз = new String("wither/wither_armor 1 1");
   private static final String Ср = new String("wither/wither_invulnerable 1 1");
   private static final String СГ = new String("wolf/wolf 2 1");
   private static final String Ст = new String("wolf/wolf_angry 2 1");
   private static final String СА = new String("wolf/wolf_angry_baby 1 1");
   private static final String Сг = new String("wolf/wolf_armor_crackiness_high 2 1");
   private static final String СЖ = new String("wolf/wolf_armor_crackiness_low 2 1");
   private static final String СЭ = new String("wolf/wolf_armor_crackiness_medium 2 1");
   private static final String СЙ = new String("wolf/wolf_ashen 2 1");
   private static final String СФ = new String("wolf/wolf_ashen_angry 2 1");
   private static final String СЮ = new String("wolf/wolf_ashen_angry_baby 1 1");
   private static final String Съ = new String("wolf/wolf_ashen_baby 1 1");
   private static final String СЛ = new String("wolf/wolf_ashen_tame 2 1");
   private static final String СO = new String("wolf/wolf_ashen_tame_baby 1 1");
   private static final String СТ = new String("wolf/wolf_baby 1 1");
   private static final String СЧ = new String("wolf/wolf_black 2 1");
   private static final String Св = new String("wolf/wolf_black_angry 2 1");
   private static final String Сж = new String("wolf/wolf_black_angry_baby 1 1");
   private static final String Сщ = new String("wolf/wolf_black_baby 1 1");
   private static final String С7 = new String("wolf/wolf_black_tame 2 1");
   private static final String Сl = new String("wolf/wolf_black_tame_baby 1 1");
   private static final String Со = new String("wolf/wolf_chestnut 2 1");
   private static final String СЪ = new String("wolf/wolf_chestnut_angry 2 1");
   private static final String Сй = new String("wolf/wolf_chestnut_angry_baby 1 1");
   private static final String СЯ = new String("wolf/wolf_chestnut_baby 1 1");
   private static final String СЦ = new String("wolf/wolf_chestnut_tame 2 1");
   private static final String С4 = new String("wolf/wolf_chestnut_tame_baby 1 1");
   private static final String Ся = new String("wolf/wolf_collar 2 1");
   private static final String С5 = new String("wolf/wolf_collar_baby 1 1");
   private static final String Сэ = new String("wolf/wolf_rusty 2 1");
   private static final String С2 = new String("wolf/wolf_rusty_angry 2 1");
   private static final String С6 = new String("wolf/wolf_rusty_angry_baby 1 1");
   private static final String С8 = new String("wolf/wolf_rusty_baby 1 1");
   private static final String Сю = new String("wolf/wolf_rusty_tame 2 1");
   private static final String См = new String("wolf/wolf_rusty_tame_baby 1 1");
   private static final String Сь = new String("wolf/wolf_snowy 2 1");
   private static final String Си = new String("wolf/wolf_snowy_angry 2 1");
   private static final String Се = new String("wolf/wolf_snowy_angry_baby 1 1");
   private static final String СМ = new String("wolf/wolf_snowy_baby 1 1");
   private static final String Сч = new String("wolf/wolf_snowy_tame 2 1");
   private static final String Сп = new String("wolf/wolf_snowy_tame_baby 1 1");
   private static final String СЫ = new String("wolf/wolf_spotted 2 1");
   private static final String С诶 = new String("wolf/wolf_spotted_angry 2 1");
   private static final String СБ = new String("wolf/wolf_spotted_angry_baby 1 1");
   private static final String С西 = new String("wolf/wolf_spotted_baby 1 1");
   private static final String СК = new String("wolf/wolf_spotted_tame 2 1");
   private static final String С弟 = new String("wolf/wolf_spotted_tame_baby 1 1");
   private static final String СО = new String("wolf/wolf_striped 2 1");
   private static final String СВ = new String("wolf/wolf_striped_angry 2 1");
   private static final String СЬ = new String("wolf/wolf_striped_angry_baby 1 1");
   private static final String СУ = new String("wolf/wolf_striped_baby 1 1");
   private static final String Сб = new String("wolf/wolf_striped_tame 2 1");
   private static final String СС = new String("wolf/wolf_striped_tame_baby 1 1");
   private static final String Сд = new String("wolf/wolf_tame 2 1");
   private static final String СИ = new String("wolf/wolf_tame_baby 1 1");
   private static final String С9 = new String("wolf/wolf_woods 2 1");
   private static final String Ск = new String("wolf/wolf_woods_angry 2 1");
   private static final String С3 = new String("wolf/wolf_woods_angry_baby 1 1");
   private static final String С衣 = new String("wolf/wolf_woods_baby 1 1");
   private static final String СХ = new String("wolf/wolf_woods_tame 2 1");
   private static final String С1 = new String("wolf/wolf_woods_tame_baby 1 1");
   private static final String Сн = new String("zombie/drowned 1 1");
   private static final String С_ = new String("zombie/drowned_baby 1 1");
   private static final String С0 = new String("zombie/drowned_outer_layer 1 1");
   private static final String Су = new String("zombie/drowned_outer_layer_baby 1 1");
   private static final String СI = new String("zombie/husk 1 1");
   private static final String Сы = new String("zombie/husk_baby 1 1");
   private static final String Сш = new String("zombie/zombie 1 1");
   private static final String Сц = new String("zombie/zombie_baby 1 1");
   private static final String дЕ = new String("zombie_villager/baby/desert 1 1");
   private static final String дЗ = new String("zombie_villager/baby/jungle 1 1");
   private static final String дН = new String("zombie_villager/baby/plains 1 1");
   private static final String дЩ = new String("zombie_villager/baby/savanna 1 1");
   private static final String да = new String("zombie_villager/baby/snow 1 1");
   private static final String дс = new String("zombie_villager/baby/swamp 1 1");
   private static final String дх = new String("zombie_villager/baby/taiga 1 1");
   private static final String д必 = new String("zombie_villager/profession/armorer 1 1");
   private static final String дП = new String("zombie_villager/profession/butcher 1 1");
   private static final String дф = new String("zombie_villager/profession/cartographer 1 1");
   private static final String дл = new String("zombie_villager/profession/cleric 1 1");
   private static final String дД = new String("zombie_villager/profession/farmer 1 1");
   private static final String дШ = new String("zombie_villager/profession/fisherman 1 1");
   private static final String дР = new String("zombie_villager/profession/fletcher 1 1");
   private static final String дз = new String("zombie_villager/profession/leatherworker 1 1");
   private static final String др = new String("zombie_villager/profession/librarian 1 1");
   private static final String дГ = new String("zombie_villager/profession/mason 1 1");
   private static final String дт = new String("zombie_villager/profession/nitwit 1 1");
   private static final String дА = new String("zombie_villager/profession/shepherd 1 1");
   private static final String дг = new String("zombie_villager/profession/toolsmith 1 1");
   private static final String дЖ = new String("zombie_villager/profession/weaponsmith 1 1");
   private static final String дЭ = new String("zombie_villager/profession_level/diamond 1 1");
   private static final String дЙ = new String("zombie_villager/profession_level/emerald 1 1");
   private static final String дФ = new String("zombie_villager/profession_level/gold 1 1");
   private static final String дЮ = new String("zombie_villager/profession_level/iron 1 1");
   private static final String дъ = new String("zombie_villager/profession_level/stone 1 1");
   private static final String дЛ = new String("zombie_villager/type/desert 1 1");
   private static final String дO = new String("zombie_villager/type/jungle 1 1");
   private static final String дТ = new String("zombie_villager/type/plains 1 1");
   private static final String дЧ = new String("zombie_villager/type/savanna 1 1");
   private static final String дв = new String("zombie_villager/type/snow 1 1");
   private static final String дж = new String("zombie_villager/type/swamp 1 1");
   private static final String дщ = new String("zombie_villager/type/taiga 1 1");
   private static final String д7 = new String("zombie_villager/zombie_villager 1 1");
   private static final String дl = new String("zombie_villager/zombie_villager_baby 1 1");
   private static final String[] Ю = new String[]{
      西Б,
      西西,
      西К,
      西弟,
      西О,
      西В,
      西Ь,
      西У,
      西б,
      西С,
      西д,
      西И,
      西9,
      西к,
      西3,
      西衣,
      西Х,
      西1,
      西н,
      西_,
      西0,
      西у,
      西I,
      西ы,
      西ш,
      西ц,
      КЕ,
      КЗ,
      КН,
      КЩ,
      Ка,
      Кс,
      Кх,
      К必,
      КП,
      Кф,
      Кл,
      КД,
      КШ,
      КР,
      Кз,
      Кр,
      КГ,
      Кт,
      КА,
      Кг,
      КЖ,
      КЭ,
      КЙ,
      КФ,
      КЮ,
      Къ,
      КЛ,
      КO,
      КТ,
      КЧ,
      Кв,
      Кж,
      Кщ,
      К7,
      Кl,
      Ко,
      КЪ,
      Кй,
      КЯ,
      КЦ,
      К4,
      Кя,
      К5,
      Кэ,
      К2,
      К6,
      К8,
      Кю,
      Км,
      Кь,
      Ки,
      Ке,
      КМ,
      Кч,
      Кп,
      КЫ,
      К诶,
      КБ,
      К西,
      КК,
      К弟,
      КО,
      КВ,
      КЬ,
      КУ,
      Кб,
      КС,
      Кд,
      КИ,
      К9,
      Кк,
      К3,
      К衣,
      КХ,
      К1,
      Кн,
      К_,
      К0,
      Ку,
      КI,
      Кы,
      Кш,
      Кц,
      弟Е,
      弟З,
      弟Н,
      弟Щ,
      弟а,
      弟с,
      弟х,
      弟必,
      弟П,
      弟ф,
      弟л,
      弟Д,
      弟Ш,
      弟Р,
      弟з,
      弟р,
      弟Г,
      弟т,
      弟А,
      弟г,
      弟Ж,
      弟Э,
      弟Й,
      弟Ф,
      弟Ю,
      弟ъ,
      弟Л,
      弟O,
      弟Т,
      弟Ч,
      弟в,
      弟ж,
      弟щ,
      弟7,
      弟l,
      弟о,
      弟Ъ,
      弟й,
      弟Я,
      弟Ц,
      弟4,
      弟я,
      弟5,
      弟э,
      弟2,
      弟6,
      弟8,
      弟ю,
      弟м,
      弟ь,
      弟и,
      弟е,
      弟М,
      弟ч,
      弟п,
      弟Ы,
      弟诶,
      弟Б,
      弟西,
      弟К,
      弟弟,
      弟О,
      弟В,
      弟Ь,
      弟У,
      弟б,
      弟С,
      弟д,
      弟И,
      弟9,
      弟к,
      弟3,
      弟衣,
      弟Х,
      弟1,
      弟н,
      弟_,
      弟0,
      弟у,
      弟I,
      弟ы,
      弟ш,
      弟ц,
      ОЕ,
      ОЗ,
      ОН,
      ОЩ,
      Оа,
      Ос,
      Ох,
      О必,
      ОП,
      Оф,
      Ол,
      ОД,
      ОШ,
      ОР,
      Оз,
      Ор,
      ОГ,
      От,
      ОА,
      Ог,
      ОЖ,
      ОЭ,
      ОЙ,
      ОФ,
      ОЮ,
      Оъ,
      ОЛ,
      ОO,
      ОТ,
      ОЧ,
      Ов,
      Ож,
      Ощ,
      О7,
      Оl,
      Оо,
      ОЪ,
      Ой,
      ОЯ,
      ОЦ,
      О4,
      Оя,
      О5,
      Оэ,
      О2,
      О6,
      О8,
      Ою,
      Ом,
      Оь,
      Ои,
      Ое,
      ОМ,
      Оч,
      Оп,
      ОЫ,
      О诶,
      ОБ,
      О西,
      ОК,
      О弟,
      ОО,
      ОВ,
      ОЬ,
      ОУ,
      Об,
      ОС,
      Од,
      ОИ,
      О9,
      Ок,
      О3,
      О衣,
      ОХ,
      О1,
      Он,
      О_,
      О0,
      Оу,
      ОI,
      Оы,
      Ош,
      Оц,
      ВЕ,
      ВЗ,
      ВН,
      ВЩ,
      Ва,
      Вс,
      Вх,
      В必,
      ВП,
      Вф,
      Вл,
      ВД,
      ВШ,
      ВР,
      Вз,
      Вр,
      ВГ,
      Вт,
      ВА,
      Вг,
      ВЖ,
      ВЭ,
      ВЙ,
      ВФ,
      ВЮ,
      Въ,
      ВЛ,
      ВO,
      ВТ,
      ВЧ,
      Вв,
      Вж,
      Вщ,
      В7,
      Вl,
      Во,
      ВЪ,
      Вй,
      ВЯ,
      ВЦ,
      В4,
      Вя,
      В5,
      Вэ,
      В2,
      В6,
      В8,
      Вю,
      Вм,
      Вь,
      Ви,
      Ве,
      ВМ,
      Вч,
      Вп,
      ВЫ,
      В诶,
      ВБ,
      В西,
      ВК,
      В弟,
      ВО,
      ВВ,
      ВЬ,
      ВУ,
      Вб,
      ВС,
      Вд,
      ВИ,
      В9,
      Вк,
      В3,
      В衣,
      ВХ,
      В1,
      Вн,
      В_,
      В0,
      Ву,
      ВI,
      Вы,
      Вш,
      Вц,
      ЬЕ,
      ЬЗ,
      ЬН,
      ЬЩ,
      Ьа,
      Ьс,
      Ьх,
      Ь必,
      ЬП,
      Ьф,
      Ьл,
      ЬД,
      ЬШ,
      ЬР,
      Ьз,
      Ьр,
      ЬГ,
      Ьт,
      ЬА,
      Ьг,
      ЬЖ,
      ЬЭ,
      ЬЙ,
      ЬФ,
      ЬЮ,
      Ьъ,
      ЬЛ,
      ЬO,
      ЬТ,
      ЬЧ,
      Ьв,
      Ьж,
      Ьщ,
      Ь7,
      Ьl,
      Ьо,
      ЬЪ,
      Ьй,
      ЬЯ,
      ЬЦ,
      Ь4,
      Ья,
      Ь5,
      Ьэ,
      Ь2,
      Ь6,
      Ь8,
      Ью,
      Ьм,
      Ьь,
      Ьи,
      Ье,
      ЬМ,
      Ьч,
      Ьп,
      ЬЫ,
      Ь诶,
      ЬБ,
      Ь西,
      ЬК,
      Ь弟,
      ЬО,
      ЬВ,
      ЬЬ,
      ЬУ,
      Ьб,
      ЬС,
      Ьд,
      ЬИ,
      Ь9,
      Ьк,
      Ь3,
      Ь衣,
      ЬХ,
      Ь1,
      Ьн,
      Ь_,
      Ь0,
      Ьу,
      ЬI,
      Ьы,
      Ьш,
      Ьц,
      УЕ,
      УЗ,
      УН,
      УЩ,
      Уа,
      Ус,
      Ух,
      У必,
      УП,
      Уф,
      Ул,
      УД,
      УШ,
      УР,
      Уз,
      Ур,
      УГ,
      Ут,
      УА,
      Уг,
      УЖ,
      УЭ,
      УЙ,
      УФ,
      УЮ,
      Уъ,
      УЛ,
      УO,
      УТ,
      УЧ,
      Ув,
      Уж,
      Ущ,
      У7,
      Уl,
      Уо,
      УЪ,
      Уй,
      УЯ,
      УЦ,
      У4,
      Уя,
      У5,
      Уэ,
      У2,
      У6,
      У8,
      Ую,
      Ум,
      Уь,
      Уи,
      Уе,
      УМ,
      Уч,
      Уп,
      УЫ,
      У诶,
      УБ,
      У西,
      УК,
      У弟,
      УО,
      УВ,
      УЬ,
      УУ,
      Уб,
      УС,
      Уд,
      УИ,
      У9,
      Ук,
      У3,
      У衣,
      УХ,
      У1,
      Ун,
      У_,
      У0,
      Уу,
      УI,
      Уы,
      Уш,
      Уц,
      бЕ,
      бЗ,
      бН,
      бЩ,
      ба,
      бс,
      бх,
      б必,
      бП,
      бф,
      бл,
      бД,
      бШ,
      бР,
      бз,
      бр,
      бГ,
      бт,
      бА,
      бг,
      бЖ,
      бЭ,
      бЙ,
      бФ,
      бЮ,
      бъ,
      бЛ,
      бO,
      бТ,
      бЧ,
      бв,
      бж,
      бщ,
      б7,
      бl,
      бо,
      бЪ,
      бй,
      бЯ,
      бЦ,
      б4,
      бя,
      б5,
      бэ,
      б2,
      б6,
      б8,
      бю,
      бм,
      бь,
      би,
      бе,
      бМ,
      бч,
      бп,
      бЫ,
      б诶,
      бБ,
      б西,
      бК,
      б弟,
      бО,
      бВ,
      бЬ,
      бУ,
      бб,
      бС,
      бд,
      бИ,
      б9,
      бк,
      б3,
      б衣,
      бХ,
      б1,
      бн,
      б_,
      б0,
      бу,
      бI,
      бы,
      бш,
      бц,
      СЕ,
      СЗ,
      СН,
      СЩ,
      Са,
      Сс,
      Сх,
      С必,
      СП,
      Сф,
      Сл,
      СД,
      СШ,
      СР,
      Сз,
      Ср,
      СГ,
      Ст,
      СА,
      Сг,
      СЖ,
      СЭ,
      СЙ,
      СФ,
      СЮ,
      Съ,
      СЛ,
      СO,
      СТ,
      СЧ,
      Св,
      Сж,
      Сщ,
      С7,
      Сl,
      Со,
      СЪ,
      Сй,
      СЯ,
      СЦ,
      С4,
      Ся,
      С5,
      Сэ,
      С2,
      С6,
      С8,
      Сю,
      См,
      Сь,
      Си,
      Се,
      СМ,
      Сч,
      Сп,
      СЫ,
      С诶,
      СБ,
      С西,
      СК,
      С弟,
      СО,
      СВ,
      СЬ,
      СУ,
      Сб,
      СС,
      Сд,
      СИ,
      С9,
      Ск,
      С3,
      С衣,
      СХ,
      С1,
      Сн,
      С_,
      С0,
      Су,
      СI,
      Сы,
      Сш,
      Сц,
      дЕ,
      дЗ,
      дН,
      дЩ,
      да,
      дс,
      дх,
      д必,
      дП,
      дф,
      дл,
      дД,
      дШ,
      дР,
      дз,
      др,
      дГ,
      дт,
      дА,
      дг,
      дЖ,
      дЭ,
      дЙ,
      дФ,
      дЮ,
      дъ,
      дЛ,
      дO,
      дТ,
      дЧ,
      дв,
      дж,
      дщ,
      д7,
      дl
   };
   private static final Map<String, long[]> НЙ = 必();

   private static Map<String, long[]> 必() {
      HashMap var0 = new HashMap(Ю.length * 2);

      for (String sx : Ю) {
         int sxx = sx.indexOf(32);
         int sxxx = sx.indexOf(32, sxx + 1);
         var0.put(sx.substring(0, sxx), new long[]{Long.parseLong(sx.substring(sxx + 1, sxxx)), Long.parseLong(sx.substring(sxxx + 1))});
      }

      return Map.copyOf(var0);
   }

   private EntityTextureAspectRatios() {
      throw new UnsupportedOperationException(西诶);
   }

   public static boolean matchesKnownAspectRatio(String var0, int var1, int var2) {
      if (var1 > 0 && var2 > 0 && var0.startsWith(西М) && var0.endsWith(西ч)) {
         long[] var3 = НЙ.get(var0.substring(西п.length(), var0.length() - 西Ы.length()));
         return var3 == null || var3[0] * (long)var2 == var3[1] * (long)var1;
      } else {
         return true;
      }
   }
}
