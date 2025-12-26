#!/bin/bash

echo "════════════════════════════════════════════════════════════"
echo "ТЕСТ 1: Одинаковые символы (10 * '1')"
echo "════════════════════════════════════════════════════════════"
echo

echo "Исходный файл: test_files/test1.txt"
echo "Содержимое:"
cat ../test_files/test1.txt
echo ""
echo "Размер: $(wc -c < ../test_files/test1.txt) байт"
echo

echo "Кодирование..."
java HuffmanCoder -encode ../test_files/test1.txt ../encoded_files/test1.huff
echo

echo "Размер закодированного файла: $(wc -c < ../encoded_files/test1.huff) байт"
echo

echo "Декодирование..."
java HuffmanCoder -decode ../encoded_files/test1.huff ../decoded_files/test1_decoded.txt
echo

echo "Проверка корректности:"
if diff ../test_files/test1.txt ../decoded_files/test1_decoded.txt > /dev/null; then
    echo "   ✓ Файлы идентичны - УСПЕШНО!"
else
    echo "   ✗ ОШИБКА: Файлы не совпадают!"
    exit 1
fi
echo

echo "════════════════════════════════════════════════════════════"
echo "ТЕСТ 2: Три разных символа (10, 5, 5)"
echo "════════════════════════════════════════════════════════════"
echo

echo "Исходный файл: test_files/test2.txt"
echo "Содержимое:"
cat ../test_files/test2.txt
echo ""
echo "Размер: $(wc -c < ../test_files/test2.txt) байт"
echo

echo "Кодирование..."
java HuffmanCoder -encode ../test_files/test2.txt ../encoded_files/test2.huff
echo

echo "Размер закодированного файла: $(wc -c < ../encoded_files/test2.huff) байт"
echo

echo "Декодирование..."
java HuffmanCoder -decode ../encoded_files/test2.huff ../decoded_files/test2_decoded.txt
echo

echo "Проверка корректности:"
if diff ../test_files/test2.txt ../decoded_files/test2_decoded.txt > /dev/null; then
    echo "   ✓ Файлы идентичны - УСПЕШНО!"
else
    echo "   ✗ ОШИБКА: Файлы не совпадают!"
    exit 1
fi
echo

echo "════════════════════════════════════════════════════════════"
echo "ТЕСТ 3: Бинарный класс-файл (HuffmanCoder.class)"
echo "════════════════════════════════════════════════════════════"
echo

echo "Исходный файл: src/HuffmanCoder.class"
ORIGINAL_SIZE=$(wc -c < HuffmanCoder.class)
echo "Размер: $ORIGINAL_SIZE байт"
echo

echo "Кодирование..."
java HuffmanCoder -encode HuffmanCoder.class ../encoded_files/HuffmanCoder.class.huff
echo

ENCODED_SIZE=$(wc -c < ../encoded_files/HuffmanCoder.class.huff)
echo "Размер закодированного файла: $ENCODED_SIZE байт"
COMPRESSION=$((100 - (ENCODED_SIZE * 100 / ORIGINAL_SIZE)))
echo "Эффективность сжатия: $COMPRESSION%"
echo

echo "Декодирование..."
java HuffmanCoder -decode ../encoded_files/HuffmanCoder.class.huff ../decoded_files/HuffmanCoder_decoded.class
echo

DECODED_SIZE=$(wc -c < ../decoded_files/HuffmanCoder_decoded.class)
echo "Проверка корректности:"
if cmp HuffmanCoder.class ../decoded_files/HuffmanCoder_decoded.class > /dev/null 2>&1; then
    echo "   ✓ Файлы идентичны - УСПЕШНО!"
    echo "   ✓ Размер восстановленного файла: $DECODED_SIZE байт"
else
    echo "   ✗ ОШИБКА: Файлы не совпадают!"
    exit 1
fi
echo