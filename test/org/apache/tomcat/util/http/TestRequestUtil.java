/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.apache.tomcat.util.http;

import org.junit.Assert;
import org.junit.Test;

public class TestRequestUtil {

    @Test
    public void testNormalize01() {
        doTestNormalize("//something", "/something");
    }

    @Test
    public void testNormalize02() {
        doTestNormalize("some//thing", "/some/thing");
    }

    @Test
    public void testNormalize03() {
        doTestNormalize("something//", "/something/");
    }

    @Test
    public void testNormalize04() {
        doTestNormalize("//", "/");
    }

        @Test
    public void testNormalize05() {
        doTestNormalize("//", "/");
    }

    @Test
    public void testNormalize06() {
        doTestNormalize("///", "/");
    }

    @Test
    public void testNormalize07() {
        doTestNormalize("////", "/");
    }

    @Test
    public void testNormalize08() {
        doTestNormalize("/.", "/");
    }

    @Test
    public void testNormalize09() {
        doTestNormalize("/./", "/");
    }

    @Test
    public void testNormalize10() {
        doTestNormalize(".", "/");
    }

    @Test
    public void testNormalize11() {
        doTestNormalize("/..", null);
    }

    @Test
    public void testNormalize12() {
        doTestNormalize("/../", null);
    }

    @Test
    public void testNormalize13() {
        doTestNormalize("..", null);
    }

    @Test
    public void testNormalize14() {
        doTestNormalize("//..", null);
    }

    @Test
    public void testNormalize15() {
        doTestNormalize("//../", null);
    }

    @Test
    public void testNormalize16() {
        doTestNormalize("/./..", null);
    }

    @Test
    public void testNormalize17() {
        doTestNormalize("/./../", null);
    }

    @Test
    public void testNormalize18() {
        doTestNormalize("/a/../..", null);
    }

    @Test
    public void testNormalize19() {
        doTestNormalize("/a/../../", null);
    }

    @Test
    public void testNormalize20() {
        doTestNormalize("/a/..", "/");
    }

    @Test
    public void testNormalize21() {
        doTestNormalize("/a/.", "/a");
    }

    @Test
    public void testNormalize22() {
        doTestNormalize("/a/../", "/");
    }

    @Test
    public void testNormalize23() {
        doTestNormalize("/a/./", "/a/");
    }

    @Test
    public void testNormalize24() {
        doTestNormalize("/a/b/..", "/a");
    }

    @Test
    public void testNormalize25() {
        doTestNormalize("/a/b/.", "/a/b");
    }

    @Test
    public void testNormalize26() {
        doTestNormalize("/a/b/../", "/a/");
    }

    @Test
    public void testNormalize27() {
        doTestNormalize("/a/b/./", "/a/b/");
    }

    @Test
    public void testNormalizeMixedSegments() {
        doTestNormalize("/a/./b/../c//d/./../e/", "/a/c/e/");
        doTestNormalize("/a/b/../../..", null);
        doTestNormalize("/a/./../b", "/b");
        doTestNormalize("/./", "/");
        doTestNormalize("/a//../b", "/b");
    }

    /*
     * Normalization of a long run of '/' or of many '.' / '..' segments must
     * be linear. The previous implementation was O(n^2) and took many seconds
     * for inputs of this size.
     */
    @Test(timeout = 10000)
    public void testNormalizeManySlashesPerformance() {
        StringBuilder sb = new StringBuilder("/a");
        for (int i = 0; i < 200000; i++) {
            sb.append('/');
        }
        sb.append('b');
        doTestNormalize(sb.toString(), "/a/b");
    }

    @Test(timeout = 10000)
    public void testNormalizeManyDotSegmentsPerformance() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 100000; i++) {
            sb.append("/.");
        }
        for (int i = 0; i < 50000; i++) {
            sb.append("/x/..");
        }
        sb.append("/b");
        doTestNormalize(sb.toString(), "/b");
    }

    private void doTestNormalize(String input, String expected) {
        Assert.assertEquals(expected,RequestUtil.normalize(input));
    }
}
